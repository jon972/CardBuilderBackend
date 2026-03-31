package hage.jonathan.cardbuilder.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class YouTubeTranscriptService {

    private final HttpClient httpClient = HttpClient.newBuilder()
        .cookieHandler(new CookieManager(null, CookiePolicy.ACCEPT_ALL))
        .build();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String extractTranscript(String youtubeUrl) {
        String videoId = extractVideoId(youtubeUrl);
        String captionUrl = fetchCaptionUrl(videoId);
        String xml = get(captionUrl);
        return parseTranscriptXml(xml);
    }

    // --- Extraction de l'ID vidéo ---

    private String extractVideoId(String url) {
        Pattern pattern = Pattern.compile(
            "(?:youtube\\.com/watch\\?v=|youtu\\.be/|youtube\\.com/embed/)([a-zA-Z0-9_-]{11})"
        );
        Matcher matcher = pattern.matcher(url);
        if (!matcher.find()) {
            throw new IllegalArgumentException("URL YouTube invalide : " + url);
        }
        return matcher.group(1);
    }

    // --- Récupération de l'URL de la transcription via InnerTube ---

    private String fetchCaptionUrl(String videoId) {
        // 1. Extraire la clé API InnerTube depuis la page HTML
        String html = get("https://www.youtube.com/watch?v=" + videoId);
        Pattern keyPattern = Pattern.compile("\"INNERTUBE_API_KEY\":\\s*\"([a-zA-Z0-9_-]+)\"");
        Matcher keyMatcher = keyPattern.matcher(html);
        if (!keyMatcher.find()) {
            throw new RuntimeException("Impossible d'extraire la clé InnerTube depuis la page YouTube.");
        }
        String apiKey = keyMatcher.group(1);

        // 2. Appeler InnerTube avec le client ANDROID + la clé extraite
        String body = """
            {
              "videoId": "%s",
              "context": {
                "client": {
                  "clientName": "ANDROID",
                  "clientVersion": "20.10.38"
                }
              }
            }
            """.formatted(videoId);

        String response = post("https://www.youtube.com/youtubei/v1/player?key=" + apiKey, body);

        try {
            JsonNode root = objectMapper.readTree(response);
            JsonNode tracks = root.at("/captions/playerCaptionsTracklistRenderer/captionTracks");

            if (tracks.isMissingNode() || !tracks.isArray() || tracks.isEmpty()) {
                throw new RuntimeException("Aucune transcription disponible pour cette vidéo.");
            }

            // Préférer la piste française, sinon prendre la première disponible
            for (JsonNode track : tracks) {
                String lang = track.path("languageCode").asText("");
                if (lang.startsWith("fr")) {
                    return track.get("baseUrl").asText();
                }
            }
            return tracks.get(0).get("baseUrl").asText();

        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du parsing des pistes de transcription.", e);
        }
    }

    // --- Parsing du XML de transcription ---

    private String parseTranscriptXml(String xml) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

            StringBuilder transcript = new StringBuilder();

            // Format <transcript><text start="...">...</text>
            NodeList textNodes = doc.getElementsByTagName("text");
            if (textNodes.getLength() > 0) {
                for (int i = 0; i < textNodes.getLength(); i++) {
                    String text = textNodes.item(i).getTextContent().trim();
                    if (!text.isEmpty()) {
                        transcript.append(text).append(" ");
                    }
                }
            } else {
                // Format 3 : <timedtext><body><p><s>...</s></p>
                NodeList pNodes = doc.getElementsByTagName("p");
                for (int i = 0; i < pNodes.getLength(); i++) {
                    Element p = (Element) pNodes.item(i);
                    NodeList sNodes = p.getElementsByTagName("s");
                    if (sNodes.getLength() > 0) {
                        StringBuilder segment = new StringBuilder();
                        for (int j = 0; j < sNodes.getLength(); j++) {
                            segment.append(sNodes.item(j).getTextContent());
                        }
                        String text = segment.toString().trim();
                        if (!text.isEmpty()) {
                            transcript.append(text).append(" ");
                        }
                    }
                }
            }

            String result = transcript.toString().trim();
            if (result.isEmpty()) {
                throw new RuntimeException("La transcription extraite est vide.");
            }
            return result;

        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du parsing du XML de transcription.", e);
        }
    }

    // --- Helpers HTTP ---

    private String get(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .header("Accept-Language", "fr-FR,fr;q=0.9")
                .GET()
                .build();
            return httpClient.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (Exception e) {
            throw new RuntimeException("Erreur HTTP GET : " + url, e);
        }
    }

    private String post(String url, String jsonBody) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .header("User-Agent", "Mozilla/5.0")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();
            return httpClient.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (Exception e) {
            throw new RuntimeException("Erreur HTTP POST : " + url, e);
        }
    }
}

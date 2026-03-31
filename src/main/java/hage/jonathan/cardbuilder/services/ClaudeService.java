package hage.jonathan.cardbuilder.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import hage.jonathan.cardbuilder.dto.DeckDto;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ClaudeService {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ClaudeService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public DeckDto generateDeckFromTranscript(String transcript, String deckTitle) {
        String prompt = """
            Tu es un expert en création de flashcards pédagogiques.
            À partir de la transcription suivante, génère un deck de flashcards.

            Règles :
            - Entre 10 et 20 cartes, couvrant les concepts clés
            - Chaque carte : une question précise (front) et une réponse concise (back)
            - Réponds UNIQUEMENT avec un JSON valide, sans texte autour, sans balises markdown

            Format JSON attendu :
            {
              "title": "%s",
              "cardDtoList": [
                {"front": "Question ?", "back": "Réponse."},
                ...
              ]
            }

            Transcription :
            %s
            """.formatted(deckTitle, truncate(transcript, 12000));

        String response = chatClient.prompt()
            .user(prompt)
            .call()
            .content();

        return parseDeckJson(response);
    }

    private DeckDto parseDeckJson(String json) {
        try {
            // Nettoyer les éventuels blocs markdown ```json ... ```
            String cleaned = json.replaceAll("(?s)```json\\s*", "").replaceAll("(?s)```\\s*", "").trim();
            return objectMapper.readValue(cleaned, DeckDto.class);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du parsing du JSON renvoyé par Claude : " + e.getMessage());
        }
    }

    private String truncate(String text, int maxChars) {
        return text.length() > maxChars ? text.substring(0, maxChars) + "..." : text;
    }
}
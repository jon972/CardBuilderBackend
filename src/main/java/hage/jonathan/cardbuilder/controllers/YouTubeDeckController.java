package hage.jonathan.cardbuilder.controllers;

import hage.jonathan.cardbuilder.dto.DeckDto;
import hage.jonathan.cardbuilder.dto.YoutubeImportRequest;
import hage.jonathan.cardbuilder.importing.Importer;
import hage.jonathan.cardbuilder.services.ClaudeService;
import hage.jonathan.cardbuilder.services.YouTubeTranscriptService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class YouTubeDeckController {

    private final YouTubeTranscriptService transcriptService;
    private final ClaudeService claudeService;
    private final Importer importer;

    public YouTubeDeckController(YouTubeTranscriptService transcriptService,
                                  ClaudeService claudeService,
                                  Importer importer) {
        this.transcriptService = transcriptService;
        this.claudeService = claudeService;
        this.importer = importer;
    }

    @PostMapping("/importDeck/youtube")
    public ResponseEntity<?> importFromYoutube(@RequestBody YoutubeImportRequest request) {
        try {
            String transcript = transcriptService.extractTranscript(request.url());
            DeckDto deckDto = claudeService.generateDeckFromTranscript(transcript, request.title());
            importer.importDeck(deckDto);
            return new ResponseEntity<>(deckDto, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
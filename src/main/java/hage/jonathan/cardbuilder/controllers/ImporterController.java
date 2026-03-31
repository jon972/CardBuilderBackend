package hage.jonathan.cardbuilder.controllers;

import hage.jonathan.cardbuilder.dto.DeckDto;
import hage.jonathan.cardbuilder.importing.Importer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImporterController {

    @Autowired
    private Importer importer;

    @PostMapping("/importDeck")
    public ResponseEntity<String> importDeck (@RequestBody DeckDto deckDto) {
        try {
            importer.importDeck(deckDto);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to import", HttpStatus.NOT_MODIFIED);
        }

        return new ResponseEntity<>("OK", HttpStatus.CREATED);
    }
}

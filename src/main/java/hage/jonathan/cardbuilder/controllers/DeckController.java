package hage.jonathan.cardbuilder.controllers;

import hage.jonathan.cardbuilder.dto.DeckDto;
import hage.jonathan.cardbuilder.dto.DecksTitlesDto;
import hage.jonathan.cardbuilder.services.DeckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeckController {

    @Autowired
    private DeckService deckService;

    @GetMapping("/deck/{deckName}")
    public ResponseEntity<DeckDto> getDeck(@PathVariable String deckName) {
        DeckDto deckDto = deckService.getDeck(deckName);

        return new ResponseEntity<DeckDto>(deckDto, HttpStatus.OK);

    }

    @GetMapping("/deck/titles")
    public ResponseEntity<DecksTitlesDto> getDecksTitles() {
        DecksTitlesDto decksTitlesDto = deckService.getDecksTitles();

        return new ResponseEntity<DecksTitlesDto>(decksTitlesDto, HttpStatus.OK);
    }
}

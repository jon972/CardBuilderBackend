package hage.jonathan.cardbuilder.services;

import hage.jonathan.cardbuilder.dto.DeckDto;
import hage.jonathan.cardbuilder.dto.DecksTitlesDto;
import hage.jonathan.cardbuilder.mapper.DeckMapper;
import hage.jonathan.cardbuilder.model.Deck;
import hage.jonathan.cardbuilder.respositories.DeckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeckService {

    @Autowired
    private DeckMapper deckMapper;

    @Autowired
    private DeckRepository deckRepository;

    public DeckDto getDeck(String deckName) {
        Deck deck = deckRepository.findDeck(deckName);

        return deckMapper.toDeckDto(deck);
    }

    public DecksTitlesDto getDecksTitles() {
        return deckMapper.toDecksTitlesDto(deckRepository.findAllTitles());
    }
}

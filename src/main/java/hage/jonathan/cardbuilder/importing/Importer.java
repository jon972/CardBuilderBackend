package hage.jonathan.cardbuilder.importing;

import hage.jonathan.cardbuilder.dto.CardDto;
import hage.jonathan.cardbuilder.dto.DeckDto;
import hage.jonathan.cardbuilder.model.Card;
import hage.jonathan.cardbuilder.model.Deck;
import hage.jonathan.cardbuilder.respositories.DeckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Importer {

    @Autowired
    private DeckRepository deckRepository;

    public void importDeck (DeckDto deckDto) {
        deckRepository.save(mapToDeck(deckDto));
    }

    private Deck mapToDeck(DeckDto deckDto) {
        Deck deck = new Deck();
        deck.setTitle(deckDto.title());

        deckDto.cardDtoList().forEach(cardDto -> {
            Card card = mapToCard(cardDto, deck);
            deck.getCards().add(card);
        });

        return deck;
    }

    private Card mapToCard(CardDto cardDto, Deck deck) {
        Card card = new Card();
        card.setFront(cardDto.front());
        card.setBack(cardDto.back());
        card.setDeck(deck);
        return card;
    }
}

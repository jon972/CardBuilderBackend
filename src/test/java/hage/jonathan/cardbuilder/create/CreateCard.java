package hage.jonathan.cardbuilder.create;

import hage.jonathan.cardbuilder.config.TestCardConfiguration;
import hage.jonathan.cardbuilder.model.Card;
import hage.jonathan.cardbuilder.model.Deck;
import hage.jonathan.cardbuilder.respositories.CardRepository;
import hage.jonathan.cardbuilder.respositories.DeckRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class CreateCard {

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private DeckRepository deckRepository;

    @Test
    public void testCreateCard() {
        Card card = new Card();
        card.setBack("Bonjour");
        card.setFront("Hello");

        cardRepository.save(card);
        Card card2 = cardRepository.findAll().get(0);

        Assertions.assertEquals("Hello : Bonjour" , card2.getFront() + " : " + card2.getBack());
    }

    @Test
    public void testCardOrder() {

    }

    @Test
    public void testDeckCards() {
        Card card = new Card();
        card.setBack("Bonjour");
        card.setFront("Hello");

        Deck deck = new Deck();
        deck.setTitle("Anglais");
        deck.getCards().add(card);

        deckRepository.save(deck);

        Deck deckFromDb = deckRepository.findAll().get(0);
        Assertions.assertEquals("Hello : Bonjour", deckRepository.getCardsFromDeck(deck).get(0).getFront() + " : " + deckRepository.getCardsFromDeck(deck).get(0).getBack());
    }
}

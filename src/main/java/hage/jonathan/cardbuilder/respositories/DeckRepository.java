package hage.jonathan.cardbuilder.respositories;

import hage.jonathan.cardbuilder.model.Card;
import hage.jonathan.cardbuilder.model.Deck;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DeckRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void save(Deck deck) {
        em.merge(deck);
    }

    @Transactional
    public List<Deck> findAll() {
        return this.em.createQuery("from Deck c", Deck.class).getResultList();
    }

    @Transactional
    public List<Card> getCardsFromDeck(Deck deck) {
        return deck.getCards();
    }

    @Transactional
    public Deck findDeck(String title) {
        return em.createQuery("from Deck c where c.title = :title", Deck.class)
            .setParameter("title", title)
            .getSingleResultOrNull();
    }

    public List<String> findAllTitles() {
        return em.createQuery("select d.title from Deck d", String.class).getResultList();
    }
}

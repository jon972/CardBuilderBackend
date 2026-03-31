package hage.jonathan.cardbuilder.respositories;

import hage.jonathan.cardbuilder.model.Card;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CardRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void save(Card card) {
        em.merge(card);
    }

    @Transactional
    public List<Card> findAll() {
        return this.em.createQuery("from Card c", Card.class).getResultList();
    }

    @Transactional
    public Card findByDeckTitleAndFront(String deckTitle, String front) {
        return em.createQuery(
                "from Card c where c.deck.title = :deckTitle and c.front = :front", Card.class)
            .setParameter("deckTitle", deckTitle)
            .setParameter("front", front)
            .getSingleResultOrNull();
    }
}

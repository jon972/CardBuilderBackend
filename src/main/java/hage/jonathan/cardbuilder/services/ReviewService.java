package hage.jonathan.cardbuilder.services;

import hage.jonathan.cardbuilder.dto.ReviewDto;
import hage.jonathan.cardbuilder.learning.LearningProcess;
import hage.jonathan.cardbuilder.learning.Scoring;
import hage.jonathan.cardbuilder.model.Card;
import hage.jonathan.cardbuilder.respositories.CardRepository;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    private final CardRepository cardRepository;
    private final LearningProcess learningProcess = new LearningProcess();

    public ReviewService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public void processReview(ReviewDto reviewDto) {
        Card card = cardRepository.findByDeckTitleAndFront(reviewDto.deckName(), reviewDto.cardFront());
        if (card == null) {
            throw new RuntimeException("Carte introuvable : " + reviewDto.cardFront());
        }
        Scoring scoring = Scoring.fromScore(reviewDto.score());
        learningProcess.setUserChoice(card, scoring);
        cardRepository.save(card);
    }
}

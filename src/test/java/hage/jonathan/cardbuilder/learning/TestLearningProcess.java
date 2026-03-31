package hage.jonathan.cardbuilder.learning;

import hage.jonathan.cardbuilder.model.Card;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestLearningProcess {

    @Test
    public void put_bad_to_card_reduce_score() {
        LearningProcess learningProcess = new LearningProcess();
        Card card = new Card();
        card.setScore(30d);
        double scoreBefore = card.getScore();
        learningProcess.setUserChoice(card, Scoring.A_REVOIR);
        double scoreAfter = card.getScore();

        Assertions.assertTrue(scoreAfter < scoreBefore);
    }

    @Test
    public void when_good_then_upper_scoring() {
        LearningProcess learningProcess = new LearningProcess();
        Card card = new Card();
        card.setScore(30d);
        double scoreBefore = card.getScore();
        learningProcess.setUserChoice(card, Scoring.BIEN);
        double scoreAfter = card.getScore();

        Assertions.assertTrue(scoreAfter > scoreBefore);
    }


}

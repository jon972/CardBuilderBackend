package hage.jonathan.cardbuilder.learning;

import hage.jonathan.cardbuilder.model.Card;

public class LearningProcess {

    public void setUserChoice(Card card, Scoring scoring) {
        double current = card.getScore() == null ? 1.0 : card.getScore();
        double next = switch (scoring) {
            case A_REVOIR  -> current * 0.5;
            case DIFFICILE -> current * 0.8;
            case BIEN      -> current * 1.5;
            case FACILE    -> current * 2.5;
        };
        card.setScore(Math.max(1.0, next));
    }
}

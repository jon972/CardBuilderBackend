package hage.jonathan.cardbuilder.learning;

public enum Scoring {
    A_REVOIR,   // 1
    DIFFICILE,  // 2
    BIEN,       // 3
    FACILE;     // 4

    public static Scoring fromScore(int score) {
        return switch (score) {
            case 1 -> A_REVOIR;
            case 2 -> DIFFICILE;
            case 3 -> BIEN;
            case 4 -> FACILE;
            default -> throw new IllegalArgumentException("Score invalide : " + score + " (attendu : 1-4)");
        };
    }
}

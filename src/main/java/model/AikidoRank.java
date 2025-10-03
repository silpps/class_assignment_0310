package model;

public enum AikidoRank {
    WHITE_BELT("White Belt"),
    YELLOW_BELT("Yellow Belt"),
    ORANGE_BELT("Orange Belt"),
    GREEN_BELT("Green Belt"),
    BLUE_BELT("Blue Belt"),
    BROWN_BELT("Brown Belt"),
    BLACK_BELT("Black Belt");

    private final String label;

    AikidoRank(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static AikidoRank fromLabel(String label) {
        for (AikidoRank rank : values()) {
            if (rank.label.equalsIgnoreCase(label)) {
                return rank;
            }
        }
        throw new IllegalArgumentException("Unknown label: " + label);
    }
}
package daniel_dzyuba_ron_briskin;

public enum Title {
    FIRST_DEGREE(0),
    SECOND_DEGREE(1),
    DOCTOR(2),
    PROFESSOR(3);

    private final int rank;

    Title(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }
}



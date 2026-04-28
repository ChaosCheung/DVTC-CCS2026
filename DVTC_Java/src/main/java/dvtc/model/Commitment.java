package dvtc.model;

import java.util.List;

public final class Commitment {
    private final PublicState publicState;
    private final List<List<CoEntry>> coLists;

    public Commitment(PublicState publicState, List<List<CoEntry>> coLists) {
        this.publicState = publicState;
        this.coLists = coLists;
    }

    public PublicState publicState() { return publicState; }
    public List<List<CoEntry>> coLists() { return coLists; }
}

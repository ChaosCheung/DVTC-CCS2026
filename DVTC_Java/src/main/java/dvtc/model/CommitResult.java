package dvtc.model;

public final class CommitResult {
    private final Commitment commitment;
    private final Proof proof;

    public CommitResult(Commitment commitment, Proof proof) {
        this.commitment = commitment;
        this.proof = proof;
    }

    public Commitment commitment() { return commitment; }
    public Proof proof() { return proof; }
}

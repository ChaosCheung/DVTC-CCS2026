package dvtc.model;

import java.math.BigInteger;

public final class PublicState {
    private final BigInteger S;
    private final BigInteger[] shareCommitments;

    public PublicState(BigInteger sCommitment, BigInteger[] shareCommitments) {
        this.S = sCommitment;
        this.shareCommitments = shareCommitments;
    }

    public BigInteger S() { return S; }
    public BigInteger[] shareCommitments() { return shareCommitments; }
}

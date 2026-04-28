package dvtc.model;

import dvtc.crypto.TimeLockPuzzle;

import java.math.BigInteger;

public final class CoEntry {
    private final int theta;
    private final int shareIndex;
    private final BigInteger Sij;
    private final BigInteger Yij;
    private final TimeLockPuzzle Zij;
    private final BigInteger dij;

    public CoEntry(int theta, int shareIndex, BigInteger Sij, BigInteger Yij, TimeLockPuzzle Zij, BigInteger dij) {
        this.theta = theta;
        this.shareIndex = shareIndex;
        this.Sij = Sij;
        this.Yij = Yij;
        this.Zij = Zij;
        this.dij = dij;
    }

    public int theta() { return theta; }
    public int shareIndex() { return shareIndex; }
    public BigInteger Sij() { return Sij; }
    public BigInteger Yij() { return Yij; }
    public TimeLockPuzzle Zij() { return Zij; }
    public BigInteger dij() { return dij; }
}

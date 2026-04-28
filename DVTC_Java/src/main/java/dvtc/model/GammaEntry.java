package dvtc.model;

import dvtc.crypto.TimeLockPuzzle;

import java.math.BigInteger;

public final class GammaEntry {
    private final int party;
    private final int localIndex;
    private final int theta;
    private final BigInteger Y;
    private final TimeLockPuzzle Z;

    public GammaEntry(int party, int localIndex, int theta, BigInteger Y, TimeLockPuzzle Z) {
        this.party = party;
        this.localIndex = localIndex;
        this.theta = theta;
        this.Y = Y;
        this.Z = Z;
    }

    public int party() { return party; }
    public int localIndex() { return localIndex; }
    public int theta() { return theta; }
    public BigInteger Y() { return Y; }
    public TimeLockPuzzle Z() { return Z; }

    public String encode() {
        return party + ":" + localIndex + ":" + theta + ":" + Y + ":" + Z.tag();
    }
}

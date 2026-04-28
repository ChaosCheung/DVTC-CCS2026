package dvtc.model;

import java.math.BigInteger;

public final class PiEntry {
    private final int theta;
    private final BigInteger y;
    private final BigInteger r;

    public PiEntry(int theta, BigInteger y, BigInteger r) {
        this.theta = theta;
        this.y = y;
        this.r = r;
    }

    public int theta() { return theta; }
    public BigInteger y() { return y; }
    public BigInteger r() { return r; }
}

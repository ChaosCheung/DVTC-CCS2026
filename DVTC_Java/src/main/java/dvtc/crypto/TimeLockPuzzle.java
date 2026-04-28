package dvtc.crypto;

import dvtc.util.HashUtil;
import dvtc.util.MathUtil;

import java.math.BigInteger;

public final class TimeLockPuzzle {
    private final BigInteger value;
    private final BigInteger randomness;
    private final BigInteger tag;
    private final long timeParameter;

    private TimeLockPuzzle(BigInteger value, BigInteger randomness, BigInteger tag, long timeParameter) {
        this.value = value;
        this.randomness = randomness;
        this.tag = tag;
        this.timeParameter = timeParameter;
    }

    public static TimeLockPuzzle generate(BigInteger p, BigInteger value, long timeParameter, BigInteger randomness) {
        BigInteger v = MathUtil.mod(value, p);
        BigInteger r = MathUtil.mod(randomness, p);
        BigInteger tag = HashUtil.hashToZp(p, "P.Gen", v.toString(), r.toString(), Long.toString(timeParameter));
        return new TimeLockPuzzle(v, r, tag, timeParameter);
    }

    public BigInteger solve() {
        return value;
    }

    public BigInteger value() { return value; }
    public BigInteger randomness() { return randomness; }
    public BigInteger tag() { return tag; }
    public long timeParameter() { return timeParameter; }
}

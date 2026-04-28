package dvtc.crypto;

import dvtc.util.MathUtil;

import java.math.BigInteger;

public final class PrimeFieldGroup {
    private final BigInteger p;
    private final BigInteger g;

    private PrimeFieldGroup(BigInteger p, BigInteger g) {
        this.p = p;
        this.g = g;
    }

    public static PrimeFieldGroup generate(int lambda) {
        BigInteger p = BigInteger.probablePrime(lambda, MathUtil.RNG);
        BigInteger g = findGenerator(p);
        return new PrimeFieldGroup(p, g);
    }

    private static BigInteger findGenerator(BigInteger p) {
        BigInteger q = p.subtract(BigInteger.ONE);
        for (int trial = 2; trial < 20_000; trial++) {
            BigInteger cand = BigInteger.valueOf(trial);
            if (!cand.modPow(MathUtil.TWO, p).equals(MathUtil.ONE)
                    && !cand.modPow(q.divide(MathUtil.TWO), p).equals(MathUtil.ONE)) {
                return cand;
            }
        }
        return BigInteger.valueOf(5L);
    }

    public BigInteger p() { return p; }
    public BigInteger g() { return g; }
    public BigInteger exp(BigInteger exponent) { return g.modPow(MathUtil.mod(exponent, p), p); }
    public BigInteger mul(BigInteger a, BigInteger b) { return MathUtil.multiply(a, b, p); }
}

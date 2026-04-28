package dvtc.util;

import java.math.BigInteger;
import java.security.SecureRandom;

public final class MathUtil {
    public static final BigInteger ZERO = BigInteger.ZERO;
    public static final BigInteger ONE = BigInteger.ONE;
    public static final BigInteger TWO = BigInteger.valueOf(2L);
    public static final SecureRandom RNG = new SecureRandom();

    private MathUtil() {}

    public static BigInteger mod(BigInteger value, BigInteger p) {
        BigInteger out = value.mod(p);
        return out.signum() < 0 ? out.add(p) : out;
    }

    public static BigInteger randomZp(BigInteger p) {
        BigInteger x;
        do {
            x = new BigInteger(p.bitLength(), RNG).mod(p);
        } while (x.signum() == 0);
        return x;
    }

    public static BigInteger inverse(BigInteger value, BigInteger p) {
        return mod(value, p).modInverse(p);
    }

    public static BigInteger pow(BigInteger base, BigInteger exponent, BigInteger p) {
        return mod(base, p).modPow(mod(exponent, p), p);
    }

    public static BigInteger multiply(BigInteger a, BigInteger b, BigInteger p) {
        return mod(a.multiply(b), p);
    }
}

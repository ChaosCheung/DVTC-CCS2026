package dvtc.crypto;

import dvtc.util.MathUtil;

import java.math.BigInteger;
import java.util.Map;

public final class ShamirSecretSharing {
    private final BigInteger p;

    public ShamirSecretSharing(BigInteger p) {
        this.p = p;
    }

    public BigInteger[] share(BigInteger secret, int numberOfShares, int threshold) {
        if (threshold < 1 || threshold > numberOfShares) {
            throw new IllegalArgumentException("invalid Shamir threshold");
        }
        BigInteger[] coefficients = new BigInteger[threshold];
        coefficients[0] = MathUtil.mod(secret, p);
        for (int i = 1; i < threshold; i++) coefficients[i] = MathUtil.randomZp(p);

        BigInteger[] shares = new BigInteger[numberOfShares + 1];
        for (int x = 1; x <= numberOfShares; x++) {
            BigInteger bx = BigInteger.valueOf(x);
            BigInteger pow = MathUtil.ONE;
            BigInteger y = MathUtil.ZERO;
            for (BigInteger coefficient : coefficients) {
                y = y.add(coefficient.multiply(pow)).mod(p);
                pow = pow.multiply(bx).mod(p);
            }
            shares[x] = MathUtil.mod(y, p);
        }
        return shares;
    }

    public BigInteger reconstruct(Map<Integer, BigInteger> shares) {
        int[] indexes = shares.keySet().stream().sorted().mapToInt(Integer::intValue).toArray();
        BigInteger result = MathUtil.ZERO;
        for (int idx : indexes) {
            BigInteger coeff = lagrangeAtZero(idx, indexes);
            result = result.add(shares.get(idx).multiply(coeff)).mod(p);
        }
        return MathUtil.mod(result, p);
    }

    public BigInteger lagrangeAtZero(int j, int[] indexes) {
        BigInteger numerator = MathUtil.ONE;
        BigInteger denominator = MathUtil.ONE;
        BigInteger xj = BigInteger.valueOf(j);
        for (int m : indexes) {
            if (m == j) continue;
            BigInteger xm = BigInteger.valueOf(m);
            numerator = numerator.multiply(xm.negate()).mod(p);
            denominator = denominator.multiply(xj.subtract(xm)).mod(p);
        }
        return MathUtil.mod(numerator.multiply(denominator.modInverse(p)), p);
    }
}

package dvtc.crypto;

import dvtc.model.PublicState;
import dvtc.util.MathUtil;

import java.math.BigInteger;

public final class DistributedKeyGeneration {
    private DistributedKeyGeneration() {}

    public static Result run(PrimeFieldGroup group, int n) {
        BigInteger masterSecret = MathUtil.randomZp(group.p());
        ShamirSecretSharing ss = new ShamirSecretSharing(group.p());
        BigInteger[] shares = ss.share(masterSecret, n, n);
        BigInteger[] commitments = new BigInteger[n + 1];
        for (int i = 1; i <= n; i++) commitments[i] = group.exp(shares[i]);
        PublicState publicState = new PublicState(group.exp(masterSecret), commitments);
        return new Result(masterSecret, shares, publicState);
    }

    public record Result(BigInteger masterSecretForDemo, BigInteger[] shares, PublicState publicState) {}
}

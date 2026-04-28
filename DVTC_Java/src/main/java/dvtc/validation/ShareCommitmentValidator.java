package dvtc.validation;

import dvtc.crypto.ShamirSecretSharing;
import dvtc.model.PublicParameters;
import dvtc.util.MathUtil;
import dvtc.util.SubsetIterator;

import java.math.BigInteger;
import java.util.List;

public final class ShareCommitmentValidator {
    private ShareCommitmentValidator() {}

    public static boolean allThresholdSubsetsReconstruct(PublicParameters pp, BigInteger expectedSi, List<BigInteger> commitments) {
        int threshold = (pp.beta() + 1) / 2;
        ShamirSecretSharing ss = new ShamirSecretSharing(pp.p());
        for (int[] subset : SubsetIterator.allSubsets(pp.beta(), threshold)) {
            BigInteger acc = MathUtil.ONE;
            for (int idx : subset) {
                BigInteger coeff = ss.lagrangeAtZero(idx, subset);
                acc = acc.multiply(commitments.get(idx - 1).modPow(coeff, pp.p())).mod(pp.p());
            }
            if (!acc.equals(expectedSi)) return false;
        }
        return true;
    }
}

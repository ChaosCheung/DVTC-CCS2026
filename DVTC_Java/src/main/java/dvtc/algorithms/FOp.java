package dvtc.algorithms;

import dvtc.crypto.ShamirSecretSharing;
import dvtc.model.CoEntry;
import dvtc.model.Commitment;
import dvtc.model.Proof;
import dvtc.model.PublicParameters;
import dvtc.util.MathUtil;

import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;

public final class FOp {
    private FOp() {}

    public static BigInteger run(PublicParameters pp, Commitment co, Proof pi) {
        ShamirSecretSharing ss = new ShamirSecretSharing(pp.p());
        Map<Integer, BigInteger> recoveredOuterShares = new LinkedHashMap<>();
        int innerThreshold = (pp.beta() + 1) / 2;

        for (int party = 1; party <= pp.n(); party++) {
            Map<Integer, BigInteger> recoveredInnerShares = new LinkedHashMap<>();
            for (CoEntry entry : co.coLists().get(party - 1)) {
                BigInteger y = entry.Zij().solve();
                if (pp.group().exp(y).equals(entry.Yij())) {
                    BigInteger sij = MathUtil.mod(entry.dij().subtract(y), pp.p());
                    recoveredInnerShares.put(entry.shareIndex(), sij);
                }
                if (recoveredInnerShares.size() >= innerThreshold) break;
            }
            if (recoveredInnerShares.size() < innerThreshold) {
                throw new IllegalStateException("force-open failed: not enough valid inner shares for party " + party);
            }
            recoveredOuterShares.put(party, ss.reconstruct(recoveredInnerShares));
        }
        return ss.reconstruct(recoveredOuterShares);
    }
}

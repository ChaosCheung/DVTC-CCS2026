package dvtc.algorithms;

import dvtc.crypto.ShamirSecretSharing;
import dvtc.crypto.TimeLockPuzzle;
import dvtc.model.*;
import dvtc.util.HashUtil;
import dvtc.util.MathUtil;

import java.math.BigInteger;
import java.util.*;

public final class Com {
    private Com() {}

    public static CommitResult run(PublicParameters pp, BigInteger[] secretShares, long T) {
        List<List<GammaEntry>> gamma = generateGamma(pp, T);
        HashPlan plan = hashPlan(pp, gamma);
        Map<Integer, GammaEntry> gammaByTheta = indexGamma(gamma);
        List<List<PiEntry>> piLists = emptyNestedLists(pp.n());
        List<List<CoEntry>> coLists = emptyNestedLists(pp.n());

        ShamirSecretSharing ss = new ShamirSecretSharing(pp.p());
        BigInteger[][] doubleShares = new BigInteger[pp.n() + 1][];
        int innerThreshold = (pp.beta() + 1) / 2;
        for (int i = 1; i <= pp.n(); i++) {
            doubleShares[i] = ss.share(secretShares[i], pp.beta(), innerThreshold);
        }

        int[] bucketCounter = new int[pp.n() + 1];
        for (int theta = 1; theta <= pp.gamma(); theta++) {
            GammaEntry ge = gammaByTheta.get(theta);
            if (!plan.bit(theta)) {
                piLists.get(ge.party() - 1).add(new PiEntry(theta, ge.Z().value(), ge.Z().randomness()));
            } else {
                int receiver = plan.receiver(theta);
                int shareIndex = ++bucketCounter[receiver];
                BigInteger sij = doubleShares[receiver][shareIndex];
                BigInteger Sij = pp.group().exp(sij);
                BigInteger dij = MathUtil.mod(sij.add(ge.Z().value()), pp.p());
                coLists.get(receiver - 1).add(new CoEntry(theta, shareIndex, Sij, ge.Y(), ge.Z(), dij));
            }
        }
        return new CommitResult(new Commitment(pp.publicState(), coLists), new Proof(gamma, piLists, plan));
    }

    private static List<List<GammaEntry>> generateGamma(PublicParameters pp, long T) {
        List<List<GammaEntry>> gamma = new ArrayList<>();
        for (int i = 1; i <= pp.n(); i++) {
            List<GammaEntry> partyEntries = new ArrayList<>();
            for (int j = 1; j <= pp.perPartyMasks(); j++) {
                int theta = (i - 1) * pp.perPartyMasks() + j;
                BigInteger y = MathUtil.randomZp(pp.p());
                BigInteger r = MathUtil.randomZp(pp.p());
                BigInteger Y = pp.group().exp(y);
                TimeLockPuzzle Z = TimeLockPuzzle.generate(pp.p(), y, T, r);
                partyEntries.add(new GammaEntry(i, j, theta, Y, Z));
            }
            gamma.add(partyEntries);
        }
        return gamma;
    }

    public static HashPlan hashPlan(PublicParameters pp, List<List<GammaEntry>> gamma) {
        List<GammaEntry> all = new ArrayList<>();
        List<String> encodings = new ArrayList<>();
        for (List<GammaEntry> entries : gamma) {
            for (GammaEntry entry : entries) {
                all.add(entry);
                encodings.add(entry.encode());
            }
        }
        Collections.sort(encodings);
        String seed = HashUtil.joinEncodings(encodings);
        all.sort(Comparator.comparingInt(GammaEntry::theta));
        all.sort(Comparator.comparing(entry -> HashUtil.hashToZp(pp.p(), "H-b", seed, String.valueOf(entry.theta()))));

        boolean[] bits = new boolean[pp.gamma() + 1];
        int[] phi = new int[pp.gamma() + 1];
        int cursor = 0;
        for (int receiver = 1; receiver <= pp.n(); receiver++) {
            for (int k = 0; k < pp.beta(); k++) {
                GammaEntry selected = all.get(cursor++);
                bits[selected.theta()] = true;
                phi[selected.theta()] = receiver;
            }
        }
        return new HashPlan(bits, phi);
    }

    public static Map<Integer, GammaEntry> indexGamma(List<List<GammaEntry>> gamma) {
        Map<Integer, GammaEntry> out = new HashMap<>();
        for (List<GammaEntry> entries : gamma) {
            for (GammaEntry entry : entries) out.put(entry.theta(), entry);
        }
        return out;
    }

    private static <T> List<List<T>> emptyNestedLists(int n) {
        List<List<T>> out = new ArrayList<>();
        for (int i = 0; i < n; i++) out.add(new ArrayList<>());
        return out;
    }
}

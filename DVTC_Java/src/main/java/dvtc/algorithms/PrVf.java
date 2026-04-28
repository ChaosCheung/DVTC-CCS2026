package dvtc.algorithms;

import dvtc.crypto.TimeLockPuzzle;
import dvtc.model.*;
import dvtc.validation.CommitmentLookup;
import dvtc.validation.PlanValidator;
import dvtc.validation.ShareCommitmentValidator;

import java.math.BigInteger;
import java.util.*;

public final class PrVf {
    private PrVf() {}

    public static boolean run(PublicParameters pp, Commitment co, Proof pi, long T) {
        HashPlan recomputedPlan = Com.hashPlan(pp, pi.gamma());
        if (!PlanValidator.samePlan(pp, pi.hashPlan(), recomputedPlan)) return false;

        Map<Integer, GammaEntry> gammaByTheta = Com.indexGamma(pi.gamma());
        for (int i = 1; i <= pp.n(); i++) {
            Map<Integer, PiEntry> piByTheta = CommitmentLookup.piByTheta(pi.piLists().get(i - 1));
            List<BigInteger> vCommitments = new ArrayList<>();

            for (int j = 1; j <= pp.perPartyMasks(); j++) {
                int theta = (i - 1) * pp.perPartyMasks() + j;
                GammaEntry gammaEntry = gammaByTheta.get(theta);
                if (gammaEntry == null) return false;

                if (!recomputedPlan.bit(theta)) {
                    if (!verifyOpenedGamma(pp, gammaEntry, piByTheta.get(theta), T)) return false;
                } else {
                    int receiver = recomputedPlan.receiver(theta);
                    CoEntry coEntry = CommitmentLookup.coByTheta(co.coLists().get(receiver - 1)).get(theta);
                    if (coEntry == null) return false;
                    if (!verifyMaskedShareEquation(pp, coEntry)) return false;
                    vCommitments.add(coEntry.Sij());
                }
            }

            if (vCommitments.size() != pp.beta()) return false;
            BigInteger expectedSi = co.publicState().shareCommitments()[i];
            if (!ShareCommitmentValidator.allThresholdSubsetsReconstruct(pp, expectedSi, vCommitments)) return false;
        }
        return true;
    }

    private static boolean verifyOpenedGamma(PublicParameters pp, GammaEntry gammaEntry, PiEntry piEntry, long T) {
        if (piEntry == null) return false;
        BigInteger expectedY = pp.group().exp(piEntry.y());
        TimeLockPuzzle regenerated = TimeLockPuzzle.generate(pp.p(), piEntry.y(), T, piEntry.r());
        return gammaEntry.Y().equals(expectedY)
                && gammaEntry.Z().tag().equals(regenerated.tag())
                && gammaEntry.Z().value().equals(piEntry.y());
    }

    private static boolean verifyMaskedShareEquation(PublicParameters pp, CoEntry coEntry) {
        BigInteger left = pp.group().exp(coEntry.dij());
        BigInteger right = coEntry.Sij().multiply(coEntry.Yij()).mod(pp.p());
        return left.equals(right);
    }
}

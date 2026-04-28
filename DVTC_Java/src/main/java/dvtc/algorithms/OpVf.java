package dvtc.algorithms;

import dvtc.model.Commitment;
import dvtc.model.PublicParameters;
import dvtc.util.MathUtil;

import java.math.BigInteger;

public final class OpVf {
    private OpVf() {}

    public static boolean run(PublicParameters pp, Commitment co, BigInteger candidateSecret) {
        BigInteger normalized = MathUtil.mod(candidateSecret, pp.p());
        return pp.group().exp(normalized).equals(co.publicState().S());
    }
}

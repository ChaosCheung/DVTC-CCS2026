package dvtc.model;

import dvtc.config.DVTCConfig;
import dvtc.crypto.PrimeFieldGroup;

import java.math.BigInteger;

public final class PublicParameters {
    private final DVTCConfig config;
    private final PrimeFieldGroup group;
    private final PublicState publicState;

    public PublicParameters(DVTCConfig config, PrimeFieldGroup group, PublicState publicState) {
        this.config = config;
        this.group = group;
        this.publicState = publicState;
    }

    public DVTCConfig config() { return config; }
    public PrimeFieldGroup group() { return group; }
    public PublicState publicState() { return publicState; }
    public BigInteger p() { return group.p(); }
    public BigInteger g() { return group.g(); }
    public int n() { return config.n(); }
    public int beta() { return config.beta(); }
    public int gamma() { return config.gamma(); }
    public int perPartyMasks() { return config.perPartyMasks(); }
}

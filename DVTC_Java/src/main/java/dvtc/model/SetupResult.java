package dvtc.model;

import java.math.BigInteger;

public final class SetupResult {
    private final PublicParameters publicParameters;
    private final BigInteger masterSecretForDemo;
    private final BigInteger[] partySecretShares;

    public SetupResult(PublicParameters publicParameters, BigInteger masterSecretForDemo, BigInteger[] partySecretShares) {
        this.publicParameters = publicParameters;
        this.masterSecretForDemo = masterSecretForDemo;
        this.partySecretShares = partySecretShares;
    }

    public PublicParameters pp() { return publicParameters; }
    public BigInteger masterSecretForDemo() { return masterSecretForDemo; }
    public BigInteger[] partySecretShares() { return partySecretShares; }
}

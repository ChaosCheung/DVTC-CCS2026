package dvtc.algorithms;

import dvtc.config.DVTCConfig;
import dvtc.crypto.DistributedKeyGeneration;
import dvtc.crypto.PrimeFieldGroup;
import dvtc.model.PublicParameters;
import dvtc.model.SetupResult;

public final class Setup {
    private Setup() {}

    public static SetupResult run(DVTCConfig config) {
        PrimeFieldGroup group = PrimeFieldGroup.generate(config.lambda());
        DistributedKeyGeneration.Result dkg = DistributedKeyGeneration.run(group, config.n());
        PublicParameters pp = new PublicParameters(config, group, dkg.publicState());
        return new SetupResult(pp, dkg.masterSecretForDemo(), dkg.shares());
    }
}

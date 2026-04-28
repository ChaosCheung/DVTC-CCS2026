package dvtc;

import dvtc.algorithms.*;
import dvtc.config.DVTCConfig;
import dvtc.io.ConsoleReporter;
import dvtc.model.CommitResult;
import dvtc.model.SetupResult;

import java.math.BigInteger;

public final class Main {
    private Main() {}

    public static void main(String[] args) {
        DVTCConfig config = DVTCConfig.fromArgs(args);
        ConsoleReporter.title("DVTC artifact starts");
        System.out.println(config);

        ConsoleReporter.title("Setup");
        SetupResult setup = Setup.run(config);
        ConsoleReporter.setupSummary(setup);

        ConsoleReporter.title("Com");
        CommitResult commit = Com.run(setup.pp(), setup.partySecretShares(), config.timeParameter());
        ConsoleReporter.commitSummary(commit);

        ConsoleReporter.title("PrVf");
        boolean preVerify = PrVf.run(setup.pp(), commit.commitment(), commit.proof(), config.timeParameter());
        System.out.println("PrVf result        : " + preVerify);

        ConsoleReporter.title("FOp");
        BigInteger opened = FOp.run(setup.pp(), commit.commitment(), commit.proof());
        System.out.println("recovered secret   : " + ConsoleReporter.shortHex(opened));

        ConsoleReporter.title("OpVf");
        boolean openVerify = OpVf.run(setup.pp(), commit.commitment(), opened);
        System.out.println("OpVf result        : " + openVerify);
        System.out.println("demo secret match  : " + setup.masterSecretForDemo().equals(opened));
    }
}

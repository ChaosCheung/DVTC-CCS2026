package dvtc.io;

import dvtc.model.CommitResult;
import dvtc.model.SetupResult;

import java.math.BigInteger;

public final class ConsoleReporter {
    private ConsoleReporter() {}

    public static void title(String text) {
        System.out.println("\n== " + text + " ==");
    }

    public static void setupSummary(SetupResult result) {
        System.out.println("p bit length        : " + result.pp().p().bitLength());
        System.out.println("n                  : " + result.pp().n());
        System.out.println("beta               : " + result.pp().beta());
        System.out.println("gamma              : " + result.pp().gamma());
        System.out.println("per-party masks    : " + result.pp().perPartyMasks());
    }

    public static void commitSummary(CommitResult result) {
        int totalCo = result.commitment().coLists().stream().mapToInt(java.util.List::size).sum();
        int totalPi = result.proof().piLists().stream().mapToInt(java.util.List::size).sum();
        System.out.println("co buckets         : " + result.commitment().coLists().size());
        System.out.println("co entries total   : " + totalCo);
        System.out.println("pi opened total    : " + totalPi);
    }

    public static String shortHex(BigInteger value) {
        String hex = value.toString(16);
        return hex.length() <= 24 ? hex : hex.substring(0, 24) + "...";
    }
}

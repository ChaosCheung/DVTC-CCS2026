package dvtc.config;

public final class DVTCConfig {
    private final int lambda;
    private final int n;
    private final int beta;
    private final int rhoNumerator;
    private final int rhoDenominator;
    private final long timeParameter;
    private final boolean verbose;

    public DVTCConfig(int lambda, int n, int beta, int rhoNumerator, int rhoDenominator, long timeParameter, boolean verbose) {
        this.lambda = lambda;
        this.n = n;
        this.beta = beta;
        this.rhoNumerator = rhoNumerator;
        this.rhoDenominator = rhoDenominator;
        this.timeParameter = timeParameter;
        this.verbose = verbose;
        validate();
    }

    public static DVTCConfig defaults() {
        return new DVTCConfig(128, 64, 14, 1, 2, 1000L, true);
    }

    public static DVTCConfig fromArgs(String[] args) {
        int lambda = args.length > 0 ? Integer.parseInt(args[0]) : 128;
        int n = args.length > 1 ? Integer.parseInt(args[1]) : 64;
        int beta = args.length > 2 ? Integer.parseInt(args[2]) : 14;
        long t = args.length > 3 ? Long.parseLong(args[3]) : 1000L;
        return new DVTCConfig(lambda, n, beta, 1, 2, t, true);
    }

    private void validate() {
        if (lambda < 64) throw new IllegalArgumentException("lambda should be at least 64 for this demo artifact");
        if (n <= 1) throw new IllegalArgumentException("n must be larger than 1");
        if (beta <= 1) throw new IllegalArgumentException("beta must be larger than 1");
        if (rhoNumerator <= 0 || rhoDenominator <= 0) throw new IllegalArgumentException("rho must be positive");
        if (rhoNumerator > rhoDenominator) throw new IllegalArgumentException("rho must be at most 1");
        if ((beta * rhoDenominator) % rhoNumerator != 0) {
            throw new IllegalArgumentException("beta/rho must be integral in this artifact");
        }
    }

    public int lambda() { return lambda; }
    public int n() { return n; }
    public int beta() { return beta; }
    public int rhoNumerator() { return rhoNumerator; }
    public int rhoDenominator() { return rhoDenominator; }
    public long timeParameter() { return timeParameter; }
    public boolean verbose() { return verbose; }
    public int perPartyMasks() { return beta * rhoDenominator / rhoNumerator; }
    public int gamma() { return n * perPartyMasks(); }
    public int expectedUncheckedCount() { return n * beta; }

    @Override
    public String toString() {
        return "lambda=" + lambda + ", n=" + n + ", beta=" + beta + ", rho=" + rhoNumerator + "/" + rhoDenominator + ", gamma=" + gamma() + ", T=" + timeParameter;
    }
}

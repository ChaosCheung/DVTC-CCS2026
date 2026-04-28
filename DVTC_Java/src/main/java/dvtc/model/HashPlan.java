package dvtc.model;

public final class HashPlan {
    private final boolean[] b;
    private final int[] phi;

    public HashPlan(boolean[] b, int[] phi) {
        this.b = b;
        this.phi = phi;
    }

    public boolean bit(int theta) { return b[theta]; }
    public int receiver(int theta) { return phi[theta]; }
    public boolean[] bits() { return b; }
    public int[] phi() { return phi; }
}

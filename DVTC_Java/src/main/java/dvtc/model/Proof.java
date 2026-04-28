package dvtc.model;

import java.util.List;

public final class Proof {
    private final List<List<GammaEntry>> gamma;
    private final List<List<PiEntry>> piLists;
    private final HashPlan hashPlan;

    public Proof(List<List<GammaEntry>> gamma, List<List<PiEntry>> piLists, HashPlan hashPlan) {
        this.gamma = gamma;
        this.piLists = piLists;
        this.hashPlan = hashPlan;
    }

    public List<List<GammaEntry>> gamma() { return gamma; }
    public List<List<PiEntry>> piLists() { return piLists; }
    public HashPlan hashPlan() { return hashPlan; }
}

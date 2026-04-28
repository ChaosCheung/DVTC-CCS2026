package dvtc.validation;

import dvtc.model.CoEntry;
import dvtc.model.PiEntry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentLookup {
    private CommitmentLookup() {}

    public static Map<Integer, CoEntry> coByTheta(List<CoEntry> entries) {
        Map<Integer, CoEntry> map = new HashMap<>();
        for (CoEntry entry : entries) map.put(entry.theta(), entry);
        return map;
    }

    public static Map<Integer, PiEntry> piByTheta(List<PiEntry> entries) {
        Map<Integer, PiEntry> map = new HashMap<>();
        for (PiEntry entry : entries) map.put(entry.theta(), entry);
        return map;
    }
}

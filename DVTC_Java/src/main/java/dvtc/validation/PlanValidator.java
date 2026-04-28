package dvtc.validation;

import dvtc.model.HashPlan;
import dvtc.model.PublicParameters;

public final class PlanValidator {
    private PlanValidator() {}

    public static boolean samePlan(PublicParameters pp, HashPlan a, HashPlan b) {
        for (int theta = 1; theta <= pp.gamma(); theta++) {
            if (a.bit(theta) != b.bit(theta)) return false;
            if (a.receiver(theta) != b.receiver(theta)) return false;
        }
        return true;
    }
}

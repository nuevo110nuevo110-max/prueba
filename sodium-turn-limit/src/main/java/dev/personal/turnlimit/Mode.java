package dev.personal.turnlimit;

/** Opciones del menu, en el orden en que se muestran. */
public enum Mode {
    OFF(-1, "No"),
    AGGRESSIVE(0, "Aggressive"),
    NORMAL(1, "Normal"),
    CONSERVATIVE(2, "Conservative");

    public final int maxTurns;
    public final String label;

    Mode(int maxTurns, String label) {
        this.maxTurns = maxTurns;
        this.label = label;
    }

    public static Mode of(int maxTurns) {
        if (maxTurns < 0) {
            return OFF;
        }
        return maxTurns == 0 ? AGGRESSIVE : maxTurns == 1 ? NORMAL : CONSERVATIVE;
    }
}

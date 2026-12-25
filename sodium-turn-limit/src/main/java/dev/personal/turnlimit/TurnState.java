package dev.personal.turnlimit;

/** Datos del recorrido para una seccion. Misma regla que SectionGraph.addNode de VulkanMod. */
public final class TurnState {
    /** A menos de estos pasos de la camara no se cuentan giros. */
    private static final int FREE_STEPS = 10;

    private int token = -1;
    private int steps;
    private int turns;
    private int sources;

    /** Marca la seccion como punto de partida si este recorrido aun no la conoce. */
    public void ensureStarted(int currentToken) {
        if (token != currentToken) {
            token = currentToken;
            steps = 0;
            turns = 0;
            sources = 0;
        }
    }

    /** Se llama cada vez que el recorrido llega a esta seccion. parent es null en un punto de partida. */
    public void reach(TurnState parent, int direction, boolean parentEmpty, int currentToken) {
        if (token != currentToken) {
            token = currentToken;
            sources = 0;
            steps = parent == null ? 0 : parent.steps + 1;
            turns = steps < FREE_STEPS ? 0 : Integer.MAX_VALUE;
        }

        sources |= 1 << direction;

        if (parent != null) {
            boolean turned = (parent.sources & (1 << direction)) == 0 && !parentEmpty;
            turns = Math.min(turns, parent.turns + (turned ? 1 : 0));
        }
    }

    public boolean allowed(int currentToken, int maxTurns) {
        return token != currentToken || turns <= maxTurns;
    }
}

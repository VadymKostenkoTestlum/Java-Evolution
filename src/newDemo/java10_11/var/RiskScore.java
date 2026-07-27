package newDemo.java10_11.var;

/**
 * Small domain value used by the var demo to show when an explicit type communicates meaning better than var.
 *
 * Key methods:
 * - getLevel(): returns the risk level.
 * - getPoints(): returns the risk points.
 * - toString(): returns readable demo output.
 */
class RiskScore {
    private final String level;
    private final int points;

    RiskScore(String level, int points) {
        this.level = level;
        this.points = points;
    }

    String getLevel() {
        return level;
    }

    int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return level + "(" + points + ")";
    }
}

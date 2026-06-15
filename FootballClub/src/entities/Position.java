package entities;

/**
 * Enum for player positions.
 */
public enum Position {
    GOALKEEPER,
    DEFENDER,
    MIDFIELDER,
    FORWARD,
    WINGER;

    // Parse from string (case-insensitive)
    public static Position fromString(String value) {
        for (Position p : Position.values()) {
            if (p.name().equalsIgnoreCase(value)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Invalid position: " + value);
    }
}

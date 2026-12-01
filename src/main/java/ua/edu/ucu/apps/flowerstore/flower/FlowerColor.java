package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours with their hex codes. An enum only lets valid colours through, while a
 * {@code setColor(String)} would accept "", "reddish" or null.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String hex;

    FlowerColor(String hex) {
        this.hex = hex;
    }

    @Override
    public String toString() {
        return hex;
    }
}

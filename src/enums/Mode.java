package enums;

public enum Mode {

    MATH, GRAPHICS;

    private static Mode currentMode;

    public static void updateMode(Mode mode) {
        currentMode = mode;
    }

    public static Mode currentMode () {
        return currentMode;
    }

    public Mode next() {
        return Mode.values()[(ordinal() + 1) % Mode.values().length];
    }

}

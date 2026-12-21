package mystery.model;

public final class Time {
    public static final int SLOTS = 12;
    public static String label(int slot) {
        int minutes = 19 * 60 + slot * 15;
        return "%d:%02dpm".formatted(minutes / 60 - 12, minutes % 60);
    }
}

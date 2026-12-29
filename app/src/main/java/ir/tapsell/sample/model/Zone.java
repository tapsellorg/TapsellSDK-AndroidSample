package ir.tapsell.sample.model;

/**
 * A zone as declared in {@code assets/tapsell.json}.
 */
public class Zone {

    public final String name;
    public final ZoneType type;

    public final String id;

    public Zone(String name, ZoneType type, String id) {
        this.name = name;
        this.type = type;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Zone: " + name;
    }
}

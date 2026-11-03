package cinema;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Cinema {
    private final String id;
    private final String name;
    private final String address;
    private final List<ScreenRoom> rooms = new ArrayList<>();

    public Cinema(String id, String name, String address) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.address = Objects.requireNonNull(address);
    }

    public void addRoom(ScreenRoom room) { rooms.add(Objects.requireNonNull(room)); }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<ScreenRoom> getRooms() { return Collections.unmodifiableList(rooms); }
}

package cinema;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class ScreenRoom {
    private final String id;
    private final String name;
    private final List<Seat> seats = new ArrayList<>();

    public ScreenRoom(String id, String name) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
    }

    public void addSeat(Seat seat) { seats.add(Objects.requireNonNull(seat)); }
    public String getId() { return id; }
    public String getName() { return name; }
    public List<Seat> getSeats() { return Collections.unmodifiableList(seats); }
}

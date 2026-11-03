package cinema;

import java.util.Objects;

public final class Seat {
    private final String id;
    private final String rowLabel;
    private final int number;
    private final SeatCategory category;

    public Seat(String id, String rowLabel, int number, SeatCategory category) {
        this.id = Objects.requireNonNull(id);
        this.rowLabel = Objects.requireNonNull(rowLabel);
        this.number = number;
        this.category = Objects.requireNonNull(category);
    }

    public String getId() { return id; }
    public String getRowLabel() { return rowLabel; }
    public int getNumber() { return number; }
    public SeatCategory getCategory() { return category; }
}

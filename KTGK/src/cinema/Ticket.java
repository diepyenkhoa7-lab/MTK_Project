package cinema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public final class Ticket {
    public enum Status { HELD, PAID, EXPIRED }

    private final String id;
    private final Seat seat;
    private final LocalDateTime showTime;
    private final BigDecimal calculatedPrice;
    private Status status;

    public Ticket(String id, Seat seat, LocalDateTime showTime, BigDecimal calculatedPrice) {
        this.id = Objects.requireNonNull(id);
        this.seat = Objects.requireNonNull(seat);
        this.showTime = Objects.requireNonNull(showTime);
        this.calculatedPrice = Objects.requireNonNull(calculatedPrice);
        this.status = Status.HELD;
    }

    public void markPaid() { status = Status.PAID; }
    public void markExpired() { status = Status.EXPIRED; }
    public String getId() { return id; }
    public Seat getSeat() { return seat; }
    public LocalDateTime getShowTime() { return showTime; }
    public BigDecimal getCalculatedPrice() { return calculatedPrice; }
    public Status getStatus() { return status; }
}

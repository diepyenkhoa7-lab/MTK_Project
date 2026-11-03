package cinema;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public final class TicketService {
    private static final Duration HOLD_DURATION = Duration.ofMinutes(10);

    private final PricingPolicy pricingPolicy;
    private final PaymentGateway paymentGateway;
    private final Clock clock;
    private final Map<String, Ticket> tickets = new HashMap<>();
    private final Map<String, LocalDateTime> holdExpirations = new HashMap<>();

    public TicketService(PricingPolicy pricingPolicy, PaymentGateway paymentGateway, Clock clock) {
        this.pricingPolicy = Objects.requireNonNull(pricingPolicy);
        this.paymentGateway = Objects.requireNonNull(paymentGateway);
        this.clock = Objects.requireNonNull(clock);
    }

    public Ticket hold(Seat seat, LocalDateTime showTime) {
        expireOldHolds();
        String id = UUID.randomUUID().toString();
        Ticket ticket = new Ticket(id, seat, showTime, pricingPolicy.calculatePrice(seat, showTime));
        tickets.put(id, ticket);
        holdExpirations.put(id, LocalDateTime.now(clock).plus(HOLD_DURATION));
        return ticket;
    }

    public PaymentResult pay(String ticketId) {
        expireOldHolds();
        Ticket ticket = tickets.get(ticketId);
        if (ticket == null || ticket.getStatus() != Ticket.Status.HELD) {
            throw new IllegalStateException("Ticket is missing, expired, or already paid");
        }
        PaymentResult result = paymentGateway.pay(ticketId, ticket.getCalculatedPrice());
        if (result.successful()) {
            ticket.markPaid();
            holdExpirations.remove(ticketId);
        }
        return result;
    }

    private void expireOldHolds() {
        LocalDateTime now = LocalDateTime.now(clock);
        holdExpirations.entrySet().removeIf(entry -> {
            if (!now.isBefore(entry.getValue())) {
                Ticket ticket = tickets.get(entry.getKey());
                if (ticket != null && ticket.getStatus() == Ticket.Status.HELD) ticket.markExpired();
                return true;
            }
            return false;
        });
    }
}

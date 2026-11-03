package bai32;

import java.math.BigDecimal;

interface MarketInvoice {
    String format(String invoiceId, BigDecimal total);
}

abstract class InvoiceCreator {
    public final MarketInvoice createInvoice() {
        return createMarketInvoice();
    }

    protected abstract MarketInvoice createMarketInvoice();
}

final class VietnamInvoiceCreator extends InvoiceCreator {
    @Override
    protected MarketInvoice createMarketInvoice() {
        return (id, total) -> "VN invoice " + id + " | VND " + total;
    }
}

final class UsaInvoiceCreator extends InvoiceCreator {
    @Override
    protected MarketInvoice createMarketInvoice() {
        return (id, total) -> "US invoice " + id + " | USD " + total;
    }
}

final class JapanInvoiceCreator extends InvoiceCreator {
    @Override
    protected MarketInvoice createMarketInvoice() {
        return (id, total) -> "Japan invoice " + id + " | JPY " + total;
    }
}

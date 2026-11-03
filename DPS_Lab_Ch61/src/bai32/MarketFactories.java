package bai32;

import java.math.BigDecimal;

final class VietnamFactory implements MarketFactory {
    @Override
    public TaxCalculator createTaxCalculator() {
        return amount -> amount.multiply(new BigDecimal("0.10"));
    }

    @Override
    public InvoiceFormatter createInvoiceFormatter() {
        return (id, total) -> "VN e-invoice " + id + " | VND " + total;
    }

    @Override
    public PaymentGateway createPaymentGateway() {
        return amount -> "VNPay accepted " + amount;
    }
}

final class UsaFactory implements MarketFactory {
    @Override
    public TaxCalculator createTaxCalculator() {
        return amount -> amount.multiply(new BigDecimal("0.08"));
    }

    @Override
    public InvoiceFormatter createInvoiceFormatter() {
        return (id, total) -> "US invoice " + id + " | USD " + total;
    }

    @Override
    public PaymentGateway createPaymentGateway() {
        return amount -> "Card network accepted " + amount;
    }
}

final class JapanFactory implements MarketFactory {
    @Override
    public TaxCalculator createTaxCalculator() {
        return amount -> amount.multiply(new BigDecimal("0.10"));
    }

    @Override
    public InvoiceFormatter createInvoiceFormatter() {
        return (id, total) -> "Japan invoice " + id + " | JPY " + total;
    }

    @Override
    public PaymentGateway createPaymentGateway() {
        return amount -> "Konbini accepted " + amount;
    }
}

final class EuroFactory implements MarketFactory {
    @Override
    public TaxCalculator createTaxCalculator() {
        return amount -> amount.multiply(new BigDecimal("0.20"));
    }

    @Override
    public InvoiceFormatter createInvoiceFormatter() {
        return (id, total) -> "EU invoice " + id + " | EUR " + total;
    }

    @Override
    public PaymentGateway createPaymentGateway() {
        return amount -> "SEPA accepted " + amount;
    }
}

package bai32;

import java.math.BigDecimal;

public final class MarketArchitectureDemo {
    private MarketArchitectureDemo() {
    }

    public static void main(String[] args) {
        showAbstractFactoryExample();
        showFactoryMethodExample();
    }

    private static void showAbstractFactoryExample() {
        MarketFactory factory = new VietnamFactory();
        BigDecimal netAmount = new BigDecimal("100.00");
        BigDecimal tax = factory.createTaxCalculator().calculateTax(netAmount);
        BigDecimal total = netAmount.add(tax);

        System.out.println(factory.createInvoiceFormatter().format("INV-001", total));
        System.out.println(factory.createPaymentGateway().charge(total));
    }

    private static void showFactoryMethodExample() {
        InvoiceCreator creator = new UsaInvoiceCreator();
        BigDecimal total = new BigDecimal("108.00");

        System.out.println(creator.createInvoice().format("INV-002", total));
    }
}

package bai32;

import java.math.BigDecimal;

interface TaxCalculator { BigDecimal calculateTax(BigDecimal net); }
interface InvoiceFormatter { String format(String invoiceId, BigDecimal total); }
interface PaymentGateway { String charge(BigDecimal amount); }
interface MarketFactory { TaxCalculator createTaxCalculator(); InvoiceFormatter createInvoiceFormatter(); PaymentGateway createPaymentGateway(); }

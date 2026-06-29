package lldd.designpatterns.decorator;

public class TestDecorator {

    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new LoggingDecorator(new CardPaymentProcessor());
        paymentProcessor.pay(100);
    }
}

interface PaymentProcessor {
    void pay(double amount);
}

class CardPaymentProcessor implements PaymentProcessor {

    @Override
    public void pay(double amount) {
        System.out.println("Card payment done");
    }
}

abstract class PaymentDecorator implements PaymentProcessor {
    protected PaymentProcessor paymentProcessor;

    PaymentDecorator(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }
}

class LoggingDecorator extends PaymentDecorator {

    LoggingDecorator(PaymentProcessor paymentProcessor) {
        super(paymentProcessor);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment started");
        this.paymentProcessor.pay(amount);
        System.out.println("Payment Completed");
    }
}
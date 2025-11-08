interface IPaymentProcessor {
    void processPayment(double amount);
}

class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата через PayPal: " + amount + " $");
    }
}

class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Оплата через Stripe: " + totalAmount + " $");
    }
}

class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;

    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }

    @Override
    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}

class QiwiPaymentSystem {
    public void sendMoney(double sum) {
        System.out.println("Оплата через Qiwi: " + sum + " $");
    }
}

class QiwiPaymentAdapter implements IPaymentProcessor {
    private QiwiPaymentSystem qiwi;

    public QiwiPaymentAdapter(QiwiPaymentSystem qiwi) {
        this.qiwi = qiwi;
    }

    @Override
    public void processPayment(double amount) {
        qiwi.sendMoney(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(100);

        IPaymentProcessor stripe = new StripePaymentAdapter(new StripePaymentService());
        stripe.processPayment(200);

        IPaymentProcessor qiwi = new QiwiPaymentAdapter(new QiwiPaymentSystem());
        qiwi.processPayment(300);
    }
}

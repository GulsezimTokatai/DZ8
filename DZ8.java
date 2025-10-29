package org.example;

interface Beverage {
    String getDescription();
    double cost();
}

class Espresso implements Beverage {
    public String getDescription() {
        return "Espresso";
    }

    public double cost() {
        return 5.0;
    }
}
class Tea implements Beverage {
    public String getDescription() {
        return "Tea";
    }

    public double cost() {
        return 3.5;
    }
}

class Latte implements Beverage {
    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 6.0;
    }
}

abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription();
    }

    public double cost() {
        return beverage.cost();
    }
}

// 4. Конкретные декораторы (добавки)
class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    public double cost() {
        return beverage.cost() + 0.8;
    }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    public double cost() {
        return beverage.cost() + 0.3;
    }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    public double cost() {
        return beverage.cost() + 1.0;
    }
}

//public class DZ8 {
//    public static void main(String[] args) {
//        Beverage order = new Espresso();
//        order = new Milk(order);
//        order = new Sugar(order);
//        order = new WhippedCream(order);
//        System.out.println("Ваш заказ: " + order.getDescription());
//        System.out.println("Итоговая стоимость: " + order.cost() + "₸");

//    }
//}

// Adapter
interface Payment {
    void pay(double amount);
}
class PayPal implements Payment {
    public void pay(double amount) {
        System.out.println("PayPal: " + amount + "₸ оплачено.");
    }
}

class Stripe {
    public void send(double sum) {
        System.out.println("Stripe: " + sum + "₸ переведено.");
    }
}

class StripeAdap implements Payment {
    private Stripe stripe;

    public StripeAdap(Stripe stripe) {
        this.stripe = stripe;
    }

    public void pay(double amount) {
        stripe.send(amount);
    }
}

class Kaspi {
    public void transfer(double money) {
        System.out.println("Kaspi: " + money + "₸ успешно оплачено!");
    }
}

class KaspiAdap implements Payment {
    private Kaspi kaspi;

    public KaspiAdap(Kaspi kaspi) {
        this.kaspi = kaspi;
    }

    public void pay(double amount) {
        kaspi.transfer(amount);
    }
}

public class DZ8 {
    public static void main(String[] args) {
        Payment p1 = new PayPal();
        Payment p2 = new StripeAdap(new Stripe());
        Payment p3 = new KaspiAdap(new Kaspi());

        p1.pay(5000);
        p2.pay(8000);
        p3.pay(10000);
    }
}


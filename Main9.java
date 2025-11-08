abstract class Beverage {
    public abstract String getDescription();
    public abstract double cost();
}

class Espresso extends Beverage {
    @Override
    public String getDescription() {
        return "Эспрессо";
    }

    @Override
    public double cost() {
        return 200;
    }
}

class Tea extends Beverage {
    @Override
    public String getDescription() {
        return "Чай";
    }

    @Override
    public double cost() {
        return 150;
    }
}

class Latte extends Beverage {
    @Override
    public String getDescription() {
        return "Латте";
    }

    @Override
    public double cost() {
        return 250;
    }
}

class Mocha extends Beverage {
    @Override
    public String getDescription() {
        return "Мокка";
    }

    @Override
    public double cost() {
        return 270;
    }
}

abstract class BeverageDecorator extends Beverage {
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

class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", молоко";
    }

    @Override
    public double cost() {
        return beverage.cost() + 50;
    }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", сахар";
    }

    @Override
    public double cost() {
        return beverage.cost() + 10;
    }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", сливки";
    }

    @Override
    public double cost() {
        return beverage.cost() + 60;
    }
}

class Vanilla extends BeverageDecorator {
    public Vanilla(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", ваниль";
    }

    @Override
    public double cost() {
        return beverage.cost() + 40;
    }
}

class Caramel extends BeverageDecorator {
    public Caramel(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", карамель";
    }

    @Override
    public double cost() {
        return beverage.cost() + 55;
    }
}

public class Main {
    public static void main(String[] args) {
        Beverage drink1 = new Espresso();
        drink1 = new Milk(drink1);
        drink1 = new Sugar(drink1);
        System.out.println(drink1.getDescription() + " = " + drink1.cost() + " тг");

        Beverage drink2 = new Latte();
        drink2 = new Vanilla(drink2);
        drink2 = new Caramel(drink2);
        drink2 = new WhippedCream(drink2);
        System.out.println(drink2.getDescription() + " = " + drink2.cost() + " тг");

        Beverage drink3 = new Mocha();
        drink3 = new Milk(drink3);
        drink3 = new Milk(drink3);
        drink3 = new Sugar(drink3);
        System.out.println(drink3.getDescription() + " = " + drink3.cost() + " тг");
    }
}


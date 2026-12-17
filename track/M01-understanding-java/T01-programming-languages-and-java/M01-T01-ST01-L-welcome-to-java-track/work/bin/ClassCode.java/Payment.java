
abstract class Payment {
    abstract void process(int amount);
}

class UpiPayment extends Payment {
    @Override 
    public void process (int amount) {
        System.out.println("UPI: " + amount);
    }
}

class CardPayment extends Payment {
    @Override 
    public void process (int amount) {
        System.out.println("Card: " + amount);
    }
}
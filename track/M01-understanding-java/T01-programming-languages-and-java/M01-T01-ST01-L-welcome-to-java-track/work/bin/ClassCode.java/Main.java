import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        Payment payment;
        if (type.equals("UPI")) {
            payment = new UpiPayment();
        } else {
            payment = new CardPayment();
        }
        payment.process(amount);
    }
}

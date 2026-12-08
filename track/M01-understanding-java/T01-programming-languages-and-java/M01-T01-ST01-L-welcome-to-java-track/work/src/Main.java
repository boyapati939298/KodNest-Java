import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Main Method is started");

        Add add = new Add(a, b);
        Substract substract = new Substract(a, b);
        Multiply multiply = new Multiply(a, b);
        Divide divide = new Divide(a, b);

        add.start();
        substract.start();
        multiply.start();
        divide.start();

        System.out.println("Final Main method completed");

        sc.close();
    }
}
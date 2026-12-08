class Divide extends Thread {

    int a, b;

    Divide(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public void run() {

        System.out.println("Starting Divide method");

        if (b == 0) {
            System.out.println("Cannot divide by zero");
            System.out.println("Final Divide method completed");
            return;
        }

        int result = a / b;

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Divide = " + result);

        System.out.println("Final Divide method completed");
    }
}
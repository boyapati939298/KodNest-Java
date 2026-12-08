class Multiply extends Thread {

    int a, b;

    Multiply(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public void run() {

        System.out.println("Starting Multiply method");

        int result = a * b;

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Multiply = " + result);

        System.out.println("Final Multiply method completed");
    }
}
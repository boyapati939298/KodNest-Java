class Substract extends Thread {

    int a, b;

    Substract(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public void run() {

        System.out.println("Starting Substract method");

        int result = a - b;

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Substract = " + result);

        System.out.println("Final Substract method completed");
    }
}
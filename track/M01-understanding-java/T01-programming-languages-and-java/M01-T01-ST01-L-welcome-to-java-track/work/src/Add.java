class Add extends Thread {

    int a, b;

    Add(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public void run() {

        System.out.println("Starting Add method");

        int sum = a + b;

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Addition = " + sum);

        System.out.println("Final Add method completed");
    }
}
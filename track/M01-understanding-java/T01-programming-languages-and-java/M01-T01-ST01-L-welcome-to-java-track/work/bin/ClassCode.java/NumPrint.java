public class NumPrint extends Thread {

    @Override
    public void run() {
        System.out.println("NumPrint method started");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("NumPrint method ended");
    }
}
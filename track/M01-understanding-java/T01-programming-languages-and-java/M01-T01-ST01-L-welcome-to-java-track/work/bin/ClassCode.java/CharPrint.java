public class CharPrint extends Thread {

    @Override
    public void run() {
        System.out.println("CharPrint method started");

        for (char ch = 'A'; ch <= 'E'; ch++) {
            System.out.println(ch);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("CharPrint method ended");
    }
}
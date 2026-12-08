public class Join {
    public static void main(String[] args) {
        System.out.println("Main method Started");

        NumPrint np = new NumPrint();
        CharPrint cp = new CharPrint();

        np.start();
        cp.start();

        try {
            np.join();
            cp.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main method Ended");
    }
}
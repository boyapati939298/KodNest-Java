public class Sync {

    public static void main(String[] args) {

        Restaurant r = new Restaurant();

        Producer p = new Producer(r);
        Consumer c = new Consumer(r);

        p.start();
        c.start();
    }
}
public class Consumer extends Thread {

    Restaurant r;

    public Consumer(Restaurant r) {
        this.r = r;
    }

    @Override
    public void run() {

        while (true) {
            r.get();
        }
    }
}
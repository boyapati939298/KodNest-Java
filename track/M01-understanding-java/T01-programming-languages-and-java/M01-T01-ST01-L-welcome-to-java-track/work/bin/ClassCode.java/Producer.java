public class Producer extends Thread {

    Restaurant r;

    public Producer(Restaurant r) {
        this.r = r;
    }

    @Override
    public void run() {

        int i = 1;

        while (true) {
            r.put(i++);
        }
    }
}
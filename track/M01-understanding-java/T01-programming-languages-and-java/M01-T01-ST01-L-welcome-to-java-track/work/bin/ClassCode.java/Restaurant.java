class Restaurant {

    int value = 0;
    boolean isEmptyValue= true;

    synchronized void put(int x) {
        if (isEmptyValue == false) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } else {
            value = x;
            System.out.println(" produced: " + value);
            isEmptyValue= false;
            notify();
        }
    }
    synchronized void get() {
        if (isEmptyValue == true) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } else {
        System.out.println(" consumed: " + value);
        isEmptyValue = true;
        notify();
        }
    }
}
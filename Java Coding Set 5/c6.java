public class c6 {
    public static void main(String[] args) {
        Thread t1 = new AscendingThread();
        Thread t2 = new DescendingThread();
        t1.setName("Ascending-Thread");
        t2.setName("Descending-Thread");
        t1.start();
        t2.start();
    }
}

class AscendingThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + ": " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}

class DescendingThread extends Thread {
    @Override
    public void run() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(getName() + ": " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}

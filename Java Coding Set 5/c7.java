public class c7 {
    public static void main(String[] args) {
        Thread even = new Thread(new NumberPrinter(2), "Even-Thread");
        Thread odd = new Thread(new NumberPrinter(1), "Odd-Thread");
        even.start();
        odd.start();
    }
}

class NumberPrinter implements Runnable {
    private int start;

    NumberPrinter(int start) {
        this.start = start;
    }

    @Override
    public void run() {
        for (int i = start; i <= 20; i += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}

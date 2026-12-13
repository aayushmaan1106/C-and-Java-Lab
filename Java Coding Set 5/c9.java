public class c9 {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.get();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}

class Buffer {
    private int value;
    private boolean full = false;

    synchronized void put(int number) throws InterruptedException {
        while (full) {
            wait();
        }
        value = number;
        full = true;
        System.out.println("Produced: " + value);
        notify();
    }

    synchronized int get() throws InterruptedException {
        while (!full) {
            wait();
        }
        full = false;
        System.out.println("Consumed: " + value);
        notify();
        return value;
    }
}

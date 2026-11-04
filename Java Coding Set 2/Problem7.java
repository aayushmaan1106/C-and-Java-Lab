import java.util.PriorityQueue;
import java.util.Comparator;

// Problem 7: Hospital Patient Queue Using PriorityQueue
public class Problem7 {

    static class Patient {
        private int id;
        private String name;
        private int priority;      // 1 = Critical, 2 = Urgent, 3 = Normal
        private int arrivalOrder;  // used to break ties

        public Patient(int id, String name, int priority, int arrivalOrder) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.arrivalOrder = arrivalOrder;
        }

        public int getPriority()     { return priority; }
        public int getArrivalOrder() { return arrivalOrder; }

        @Override
        public String toString() {
            return name + " (ID " + id + ") - Priority " + priority;
        }
    }

    static class PatientQueue {
        private PriorityQueue<Patient> queue = new PriorityQueue<>(
                Comparator.comparingInt(Patient::getPriority)
                          .thenComparingInt(Patient::getArrivalOrder));
        private int counter = 0;

        public void admit(int id, String name, int priority) {
            queue.add(new Patient(id, name, priority, counter++));
        }

        public void processAll() {
            while (!queue.isEmpty()) {
                System.out.println("Processing: " + queue.poll());
            }
        }
    }

    public static void main(String[] args) {
        PatientQueue pq = new PatientQueue();

        // Arrival order: A, B, C, D
        pq.admit(1, "Patient A", 1);
        pq.admit(2, "Patient B", 2);
        pq.admit(3, "Patient C", 1);
        pq.admit(4, "Patient D", 3);

        pq.processAll();   // A, C, B, D
    }
}

package queues;

public class Cirmain {
    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue();

        queue.insert(5);
        queue.insert(7);
        queue.insert(23);
        queue.insert(45);
        queue.insert(56);

        queue.display();

        // queue.insert(133);

        // queue.display();
    }
}

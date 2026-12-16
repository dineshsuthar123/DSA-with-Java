package queues;

public class CircularQueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    protected  int end = 0;
    protected int front =0;

    private  int size = 0;
    public CircularQueue() {
        this(DEFAULT_SIZE);
    }

    public CircularQueue(int size) {
        if (size <= 0) throw new IllegalArgumentException("Capacity must be positive");
        this.data = new int[size];
    }
    protected boolean isFull() {
        return size == data.length;
    }

    private boolean isEmpty() {
        return size == 0;
    }

    public boolean insert(int item){
        if(isFull()){
            return false;
        }
        data[end++] = item;
        end = end % data.length;
        size++;
        return true;
    }
    public int remove() throws Exception{
        if(isEmpty()){
            throw new Exception("Queue is empty");
        }
        int removed = data[front];
        front = (front + 1) % data.length;
        size--;
        return removed;
    }
    public int front() throws  Exception{
        if(isEmpty()){
            throw new Exception("Queue is empty");
        }
        return data[front];
    }
    public void display(){
        for (int i = 0; i < size; i++) {
            System.out.println(data[(front + i) % data.length] + " ");
        }
        System.out.println("END");
    }

    
}

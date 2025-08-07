public class Queues {
    int front = -1;
    int rear = -1;
    int[] queue;
    int size;

    public Queues(int size) {
        this.size = size;
        queue = new int[size];
    }

    void enqueue(int data) {
        if (isFull()) {
            System.out.println("queue overflow");
            return;
        }
        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % size;
        }
        queue[rear] = data;
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("queue underflow");
            return -1;
        }
        int temp = queue[front];
        if (front == rear) {  // only one element was present
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
        return temp;
    }

    boolean isEmpty() {
        return front == -1;
    }

    boolean isFull() {
        return ((rear + 1) % size) == front;
    }

    public static void main(String[] args) {
        Queues q = new Queues(5);
        q.enqueue(10);
        q.enqueue(20);
        System.out.println(q.dequeue());  // 10
        System.out.println(q.dequeue());  // 20
        System.out.println(q.dequeue());  // underflow, returns -1
    }
}

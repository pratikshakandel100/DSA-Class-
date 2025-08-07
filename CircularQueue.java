public class CircularQueue {
    int front = -1;
    int rear = -1;
    int queue[];
    int size;

    public CircularQueue(int size) {
        this.size = size;
        queue = new int[size];
    }

    void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full");
        } else {
            if (isEmpty()) {
                front = rear = 0;
                queue[rear] = data;
            } else {
                rear = (rear + 1) % size;
                queue[rear] = data;
            }
        }
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        int temp = front;
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
        return queue[temp];
    }

    boolean isFull() {
        return (rear + 1) % size == front;
    }

    boolean isEmpty() {
        return front == -1 && rear == -1;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue elements: ");
        int i = front;
        while (true) {
            System.out.print(queue[i] + " ");
            if (i == rear) break;
            i = (i + 1) % size;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue(5);

        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.enqueue(40);
        cq.enqueue(50); // Should be full now
        cq.display();

        cq.dequeue(); // Removes 10
        cq.dequeue(); // Removes 20
        cq.display();

        cq.enqueue(60);
        cq.enqueue(70); // Reuses freed space
        cq.display();

        cq.enqueue(80); // Should show "Queue is full"
    }
}

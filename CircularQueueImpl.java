public class CircularQueueImpl {
    int front = -1;
    int rear = -1;
    int queue[];
    int size;
    public CircularQueueImpl(int size){
        this.size = size;
        queue = new int[size];

    }
    void enqueue(int data){
        if(isFull()){
            System.out.println("queue is full");
        }
        else{
            if(isEmpty()){
                front = rear = 0;
                queue[rear] = data;

            }
            else{
                rear = (rear+1) % size;
                queue[rear] = data;

            }
        }
    }
    int dequeue(){
       if (isEmpty()){
        System.out.println("Queue is full");
        return -1;
       } 
       if(front == rear){
        int temp = front;
        front = rear = -1;
        return queue[temp];
       }
       int temp = front;
       front = (front + 1) % size;
       return queue[temp];
    }
    boolean isFull(){
        return (rear + 1) % size == front;

    }
    boolean isEmpty(){
        return front == -1 && rear == -1;
    }


    public static void main(String[] args) {
        CircularQueueImpl cq = new CircularQueueImpl(6);
        cq.enqueue(45);

    }
}
//imp
//implement stact using two queues
//implement queue using two stack

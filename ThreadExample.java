class MyThread extends Thread {
    MyThread(String name) {
        super(name);  // sets thread name
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("downloading image, " + getName() + i + ".jpg");
            try {
                Thread.sleep(500);  // half a second between prints
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        System.out.println("executing task1");
        for (int i = 0; i < 10; i++) {
            System.out.println("downloading image" + i + ".jpg");
        }
        System.out.println("executing final task");

        MyThread t1 = new MyThread("dog");
        MyThread t2 = new MyThread("cat");
        t1.start();
        t2.start();
    }
}

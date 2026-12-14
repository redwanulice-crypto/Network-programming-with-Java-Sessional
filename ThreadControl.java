
class MyThread extends Thread {
    boolean suspended = false;
    boolean stopped = false;

    public void run() {
        int i = 1;

        while (!stopped) {
            if (!suspended) {
                System.out.println(i++);
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }
        }

        System.out.println("Thread Stopped");
    }

    synchronized void suspendThread() {
        suspended = true;
    }

    synchronized void resumeThread() {
        suspended = false;
    }

    void stopThread() {
        stopped = true;
        suspended = false;
        interrupt();
    }
}

public class ThreadControl {
    public static void main(String[] args) throws Exception {
        MyThread t = new MyThread();
        t.start();

        Thread.sleep(2000);
        t.suspendThread();
        System.out.println("Thread Suspended");

        Thread.sleep(2000);
        t.resumeThread();
        System.out.println("Thread Resumed");

        Thread.sleep(2000);
        t.stopThread();
    }
}


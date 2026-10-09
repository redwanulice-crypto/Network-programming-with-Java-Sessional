
class MyThread extends Thread {
    boolean suspended = false;
    boolean stopped = false;

    public synchronized void suspendThread() {
        suspended = true;
    }

    public synchronized void resumeThread() {
        suspended = false;
        notify();
    }

    public synchronized void stopThread() {
        stopped = true;
        suspended = false;
        notify();
    }

    public void run() {
        int i = 1;

        try {
            while (!stopped) {
                synchronized (this) {
                    while (suspended && !stopped) {
                        wait();
                    }
                }

                if (stopped)
                    break;

                System.out.println(i++);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }

        System.out.println("Thread stopped");
    }
}

public class ThreadOperation {
    public static void main(String[] args)
            throws InterruptedException {
        MyThread t = new MyThread();
        t.start();

        Thread.sleep(2000);
        t.suspendThread();
        System.out.println("Thread suspended");

        Thread.sleep(2000);
        t.resumeThread();
        System.out.println("Thread resumed");

        Thread.sleep(2000);
        t.stopThread();
    }
}
class MyThread extends Thread {
    boolean suspended = false;
    boolean stopped = false;

    public void run() {
        try {
            while (!stopped) {
                synchronized (this) {
                    while (suspended && !stopped) {
                        wait();
                    }
                }

                if (!stopped) {
                    System.out.println("Thread is running...");
                    Thread.sleep(500);
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }

        System.out.println("Thread stopped.");
    }

    synchronized void suspendThread() {
        suspended = true;
    }

    synchronized void resumeThread() {
        suspended = false;
        notify();
    }

    synchronized void stopThread() {
        stopped = true;
        resumeThread();
    }
}

public class ThreadDemo {
    public static void main(String[] args) throws Exception {
        MyThread t = new MyThread();
        t.start();

        Thread.sleep(1500);
        t.suspendThread();
        System.out.println("Thread suspended.");

        Thread.sleep(1500);
        t.resumeThread();
        System.out.println("Thread resumed.");

        Thread.sleep(1500);
        t.stopThread();
        System.out.println("Stop requested.");
    }
}
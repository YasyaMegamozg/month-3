package multhireading2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainPullRequestTwo {
    public static void main(String[] args) {
        final Object mon = new Object();
        final int REPEAT_COUNT = 10;
        final char[] turn = {'A'};

        ExecutorService pool = Executors.newFixedThreadPool(3);

        Runnable printA = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < REPEAT_COUNT; i++) {
                    synchronized (mon) {
                        while (turn[0] != 'A') {
                            try {
                                mon.wait();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        System.out.print("A\n");
                        turn[0] = 'B';
                        mon.notifyAll();
                    }
                }
            }
        };

        Runnable printB = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < REPEAT_COUNT; i++) {
                    synchronized (mon) {
                        while (turn[0] != 'B') {
                            try {
                                mon.wait();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        System.out.print("B\n");
                        turn[0] = 'C';
                        mon.notifyAll();
                    }
                }
            }
        };

        Runnable printC = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < REPEAT_COUNT; i++) {
                    synchronized (mon) {
                        while (turn[0] != 'C') {
                            try {
                                mon.wait();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        System.out.print("C\n");
                        turn[0] = 'A';
                        mon.notifyAll();
                    }
                }
            }
        };

        pool.submit(printA);
        pool.submit(printB);
        pool.submit(printC);


        pool.shutdown();
    }
}

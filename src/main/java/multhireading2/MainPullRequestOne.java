package multhireading2;

public class MainPullRequestOne {
    public static void main(String[] args) {
        final Object mon = new Object();
        final int REPEAT_COUNT = 10;
        final char[] turn = {'A'};

        Thread threadA = new Thread(new Runnable() {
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
        });

        Thread threadB = new Thread(new Runnable() {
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
        });

        Thread threadC = new Thread(new Runnable() {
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
        });


        threadA.start();
        threadB.start();
        threadC.start();
    }
}
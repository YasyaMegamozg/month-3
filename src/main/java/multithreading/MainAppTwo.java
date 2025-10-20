package multithreading;

public class MainAppTwo {
    public static void main(String[] args) throws InterruptedException {
        long start = System.nanoTime();
        double[] arr = new double[100_000_000];
        int quarter = arr.length / 4;

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < quarter; i++) {
                    arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = quarter; i < quarter * 2; i++) {
                    arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
                }
            }
        });

        Thread t3 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = quarter * 2; i < quarter * 3; i++) {
                    arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
                }
            }
        });

        Thread t4 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = quarter * 3; i < arr.length; i++) {
                    arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
                }
            }
        });

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        long end = System.nanoTime();
        System.out.println("Время выполнения 4 потока: " + (end - start) / 1_000_000 + " мс");
    }
}

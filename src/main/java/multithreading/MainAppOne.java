package multithreading;

public class MainAppOne {
    public static void main(String[] args) {
        long start = System.nanoTime();
        double[] arr = massiv();
        long end = System.nanoTime();
        System.out.println("Время выполнения: " + (end - start) / 1_000_000 + " мс");

    }

    public static double[] massiv() {
        double[] arr = new double[100_000_000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
        }
        return arr;
    }

}


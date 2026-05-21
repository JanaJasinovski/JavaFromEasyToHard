package cuncurrency;

public class FibonacciConcurrent {
    private static int previous = 0;
    private static int current = 1;

    static void main() {
        Thread thread1 = new Thread(new FibonacciRunner());
        Thread thread2 = new Thread(new FibonacciRunner());

        thread1.start();
        thread2.start();
    }

    private static synchronized void calcNext() {
        int next = previous + current;
        previous = current;
        current = next;
        IO.println(current);
    }

    private static class FibonacciRunner implements Runnable {

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                calcNext();
            }
        }
    }
}

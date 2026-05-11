package csc450portfolioproject;

import java.util.concurrent.CountDownLatch;

public class Main {

    public static void main(String[] args) {

        // Latch starts at 1; thread 2 waits until thread 1 finishes.
        CountDownLatch latch = new CountDownLatch(1);

        // Thread 1: Count up to 20
        Thread countUpThread = new Thread(() -> {
            try {
                for (int i = 0; i <= 20; i++) {
                    System.out.println("[Up  ]: " + i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                latch.countDown();  // Signal completion
            }
        });

        // Thread 2: Wait for thread 1, then count down to 0
        Thread countDownThread = new Thread(() -> {
            try {
                latch.await();  // Wait until thread 1 reaches 20
                for (int i = 20; i >= 0; i--) {
                    System.out.println("[Down]: " + i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        countUpThread.start();
        countDownThread.start();
    }
}


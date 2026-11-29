
package com.veeva.corejava.Multithreading;

// Thread using Thread class
class MyThread extends Thread {

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Thread Class: " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

// Thread using Runnable interface
class MyRunnable implements Runnable {

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Runnable Interface: " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Runnable interrupted");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("Main thread started");

        // Creating first thread
        MyThread thread1 = new MyThread();

        // Creating second thread
        MyRunnable runnable = new MyRunnable();
        Thread thread2 = new Thread(runnable);

        // Starting both threads
        thread1.start();
        thread2.start();

        // Main thread waits for both threads
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
            Thread.currentThread().interrupt();
        }

        System.out.println("Main thread completed");
    }
}

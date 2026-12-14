package com.neha.corejava;

class Task extends Thread {
    @Override
    public void run() {
        System.out.println("Task running on: " + Thread.currentThread().getName());
    }
}

public class MultithreadingExample {
    public static void main(String[] args) throws InterruptedException {
        Task task = new Task();
        task.start();
        task.join();

        Runnable secondTask = () ->
                System.out.println("Runnable task on: " + Thread.currentThread().getName());

        Thread thread = new Thread(secondTask);
        thread.start();
        thread.join();
    }
}

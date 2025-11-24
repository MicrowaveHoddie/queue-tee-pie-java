package org.example;

public class QueueTees {

    private Cutie[] queue;
    private int front;
    private int rear;
    private int size;

    public QueueTees() {
        queue = new Cutie[10];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(Cutie c) {
        if (isFull()) {
            System.out.println("Queue is full, cannot add more to the queue.");
            return;
        }
        rear = (rear + 1) % queue.length;
        queue[rear] = c;
        size++;
    }

    public Cutie dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty, start adding to the queue.");
            return null;
        }
        Cutie c = queue[front];
        front = (front + 1) % queue.length;
        size--;
        return c;
    }

    public int size() {
        return size;
    }

    public boolean isFull() {
        return size == queue.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

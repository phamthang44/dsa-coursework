package com.thang;

import java.util.*;

public class MyQueue<T> implements Iterable<T> {

    private Node<T> front;
    private Node<T> rear;
    private int size;

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> current = front;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public MyQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        T removedOrder = front.data;
        front = front.next;
        size--;
        if (isEmpty()) {
            rear = null;
        }
        return removedOrder;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return front.data;
    }

    public T poll() {
        if (isEmpty()) {
            return null;
        }
        return dequeue();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> current = front;
        int index = 1;
        while (current != null) {
            sb.append("\n position: ").append(index++).append(". ").append(current.data).append("\n");
            current = current.next;
        }
        return sb.toString();
    }

    public List<T> toList() {
        List<T> list = new ArrayList<>();
        Node<T> current = front;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }

    public static void main(String[] args) {
        MyQueue<Integer> queue = new MyQueue<>();
        for (int i = 1; i <= 10; i++) {
            queue.enqueue(i * 10);
        }
        System.out.println("Queue after enqueuing 10 elements:");
        System.out.println(queue);

        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Peek: " + queue.peek());
        System.out.println("Queue after one dequeue:");
        System.out.println(queue);

        System.out.println("Iterating through queue:");
        for (Integer item : queue) {
            System.out.print(item + " ");
        }
    }
}

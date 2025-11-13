package com.thang.draft;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

// Class Node biểu diễn node của cây tổng quát
class Node {
    int value;
    List<Node> children;

    Node(int value) {
        this.value = value;
        this.children = new ArrayList<>();
    }

    void addChild(Node child) {
        children.add(child);
    }
}

// Cài đặt Queue bằng Circular Array
class CircularQueue {
    private Node[] arr;
    private int front, rear, size, capacity;

    CircularQueue(int capacity) {
        this.capacity = capacity;
        arr = new Node[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == capacity;
    }

    void enqueue(Node node) {
        if (isFull()) throw new RuntimeException("Queue is full!");
        arr[rear] = node;
        rear = (rear + 1) % capacity;
        size++;
    }

    Node dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue is empty!");
        Node node = arr[front];
        front = (front + 1) % capacity;
        size--;
        return node;
    }
}

// Class chính: Breadth-First Search demo
public class BreadthFirstSearch {

    // BFS cho tree tổng quát
    public static void bfs(Node root) {
        if (root == null) return;

        CircularQueue queue = new CircularQueue(20);
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            Node current = queue.dequeue();
            System.out.print(current.value + " ");

            // Enqueue tất cả con của node hiện tại
            for (Node child : current.children) {
                queue.enqueue(child);
            }
        }
    }

    public static void main(String[] args) {
        Node root = new Node(7);

        Node n19 = new Node(19);
        n19.addChild(new Node(1));
        n19.addChild(new Node(12));
        n19.addChild(new Node(31));

        Node n21 = new Node(21);

        Node n14 = new Node(14);
        n14.addChild(new Node(23));
        n14.addChild(new Node(6));

        root.addChild(n19);
        root.addChild(n21);
        root.addChild(n14);

        System.out.println("BFS traversal:");
        bfs(root);
    }
}

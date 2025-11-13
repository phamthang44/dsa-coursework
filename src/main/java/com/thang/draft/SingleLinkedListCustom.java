package com.thang.draft;

public class SingleLinkedListCustom<T> {

    private Node<T> front;
    private int size;

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public SingleLinkedListCustom() {
        this.front = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = front;
        front = newNode;
        size++;
    }

    public T removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        T data = front.data;
        front = front.next;
        size--;
        return data;
    }

    public void printList() {
        Node<T> current = front;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }



    public static void main(String[] args) {
        SingleLinkedListCustom<Integer> list = new SingleLinkedListCustom<>();
        for (int i = 0; i < 10; i++) {
            list.addFirst(i * 5);
        }
//        System.out.println("Size: " + list.size());
//        System.out.println("Removed: " + list.removeFirst());
//        System.out.println("Size: " + list.size());
//        System.out.println("Removed: " + list.removeFirst());
//        System.out.println("Size: " + list.size());
//        list.addFirst(4);
//        System.out.println("After added have size: " + list.size());
        list.printList();
        System.out.println("Removed: " + list.removeFirst());
        list.printList();

    }

}

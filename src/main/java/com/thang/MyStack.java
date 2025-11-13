package com.thang;

public class MyStack<T> {

    private Object[] stack;
    private int top;
    private int capacity;
//    private int size;
    private final int DEFAULT_CAPACITY = 10;

    public int size() {
        return top + 1;
    }

    public MyStack() {
        stack = new Object[DEFAULT_CAPACITY];
        capacity = DEFAULT_CAPACITY;
        top = -1;
    }

    public void push(T item) {
        if (top == capacity - 1)
            throw new RuntimeException("Stack Overflow");
        stack[++top] = item;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == -1)
            throw new RuntimeException("Stack Underflow");
        return (T) stack[top--];
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (top == -1)
            throw new RuntimeException("Stack Empty");
        return (T) stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public T get(int index) {
        checkIndex(index);
        return (T) stack[index];
    }

    public void set(int index, T value) {
        checkIndex(index);
        stack[index] = value;
    }

    private void checkIndex(int index) {
        if (index < 0 || index > top) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of range");
        }
    }
}
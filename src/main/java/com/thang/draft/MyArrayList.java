package com.thang.draft;

import java.util.*;

public class MyArrayList<T> {

    private Object[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        elements = new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    public MyArrayList(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be greater than 0");
        elements = new Object[capacity];
        size = 0;
    }

    // Thêm phần tử vào cuối
    public void add(T value) {
        ensureCapacity();
        elements[size++] = value;
    }

    // Thêm phần tử vào vị trí chỉ định
    public void add(int index, T value) {
        checkIndexForAdd(index);
        ensureCapacity();
        // dời phần tử sang phải
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = value;
        size++;
    }

    // Lấy phần tử
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }

    // Gán giá trị mới tại vị trí index
    public void set(int index, T value) {
        checkIndex(index);
        elements[index] = value;
    }

    // Xóa phần tử tại index
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        checkIndex(index);
        T oldValue = (T) elements[index];
        int moveCount = size - index - 1;
        if (moveCount > 0) {
            System.arraycopy(elements, index + 1, elements, index, moveCount);
        }
        elements[--size] = null; // giúp GC
        return oldValue;
    }

    // Trả về số phần tử
    public int size() {
        return size;
    }

    // Kiểm tra rỗng
    public boolean isEmpty() {
        return size == 0;
    }

    // Đảm bảo đủ chỗ (double capacity nếu đầy)
    private void ensureCapacity() {
        if (size == elements.length) {
            int newCapacity = elements.length * 2;
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }

    // Kiểm tra index hợp lệ cho get, set, remove
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // Kiểm tra index hợp lệ cho add
    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // In ra list
    @Override
    public String toString() {
        Object[] data = Arrays.copyOf(elements, size);
        return Arrays.toString(data);
    }


    //test MyArrayList
    public static void main(String[] args) {
        MyArrayList<Integer> list = new MyArrayList<>();
        for (int i = 0; i < 15; i++) {
            list.add(i * 10);
        }
        displayArr(list);
    }

    public static void displayArr(MyArrayList<?> arr) {
        for (int i = 0; i < arr.size(); i++) {
            System.out.println("index: " + i + " value: " + arr.get(i) + " ");
        }
    }

}

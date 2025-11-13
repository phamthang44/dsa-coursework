package com.thang.draft;

public class MergeSortLinkedList {

    // Node định nghĩa cho LinkedList
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Hàm chính để merge sort
    public static Node mergeSort(Node head) {
        // Base case: rỗng hoặc chỉ có 1 phần tử
        if (head == null || head.next == null) {
            return head;
        }

        // 1️⃣ Tìm node giữa danh sách (slow-fast pointer)
        Node middle = getMiddle(head);
        Node nextOfMiddle = middle.next;

        // Cắt danh sách làm 2
        middle.next = null;

        // 2️⃣ Đệ quy sắp xếp 2 nửa
        Node left = mergeSort(head);
        Node right = mergeSort(nextOfMiddle);

        // 3️⃣ Trộn 2 danh sách đã sắp xếp
        Node sortedList = sortedMerge(left, right);
        return sortedList;
    }

    // Hàm trộn 2 danh sách đã sắp xếp
    private static Node sortedMerge(Node a, Node b) {
        // Dùng đệ quy hoặc iterative đều được, ở đây dùng iterative
        Node dummy = new Node(0);
        Node tail = dummy;

        while (a != null && b != null) {
            if (a.data <= b.data) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }

        // Gắn phần còn lại
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }

    // Hàm tìm node giữa danh sách
    private static Node getMiddle(Node head) {
        if (head == null)
            return head;

        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // ======= Helper methods để test =======
    public static Node push(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }

    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // ======= Main để chạy thử =======
    public static void main(String[] args) {
        Node head = null;
        head = push(head, 5);
        head = push(head, 3);
        head = push(head, 8);
        head = push(head, 2);
        head = push(head, 7);
        head = push(head, 1);

        System.out.println("Linked list ban đầu:");
        printList(head);

        head = mergeSort(head);

        System.out.println("Linked list sau khi MergeSort:");
        printList(head);
    }
}


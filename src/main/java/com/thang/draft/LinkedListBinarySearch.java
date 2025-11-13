//package com.thang.draft;
//
//// Java code to implement binary search
//// on Singly Linked List
//
//class Node {
//    int data;
//    Node next;
//
//    Node(int new_data) {
//        data = new_data;
//        next = null;
//    }
//}
//
//public class LinkedListBinarySearch {
//
//    // function to find out middle element
//    static Node middle(Node start, Node last) {
//        if (start == null) {
//            return null;
//        }
//
//        if (start == last)
//            return start;
//
//        Node slow = start;
//        Node fast = start.next;
//
//        while (fast != last) {
//            fast = fast.next;
//            slow = slow.next;
//            if (fast != last) {
//                fast = fast.next;
//            }
//        }
//
//        return slow;
//    }
//
//    // Function for implementing the Binary
//    // Search on linked list
//    static boolean binarySearch(Node head, int value) {
//        Node start = head;
//        Node last = null;
//
//        while (true) {
//
//            // Find middle
//            Node mid = middle(start, last);
//
//            // If middle is empty
//            if (mid == null) {
//                return false;
//            }
//
//            // If value is present at middle
//            if (mid.data == value)
//                return true;
//
//                // If start and last node are overlapping
//            else if (start == last)
//                break;
//
//                // If value is more than mid
//            else if (mid.data < value) {
//                start = mid.next;
//            }
//
//            // If the value is less than mid.
//            else if (mid.data > value)
//                last = mid;
//        }
//
//        // value not present
//        return false;
//    }
//
//    public static void main(String[] args) {
//
//        // Create a hard-coded linked list:
//        // 1 -> 4 -> 7 -> 8 -> 9 -> 10
//        Node head = new Node(1);
//        head.next = new Node(4);
//        head.next.next = new Node(7);
//        head.next.next.next = new Node(8);
//        head.next.next.next.next = new Node(9);
//        head.next.next.next.next.next = new Node(10);
//
//        int value = 7;
//
//        if (binarySearch(head, value))
//            System.out.println("Present");
//        else
//            System.out.println("Value not present");
//    }
//}
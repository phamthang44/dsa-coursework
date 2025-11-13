package com.thang;

import com.thang.draft.MyArrayList;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Map<Integer, Book> books;
    private static Map<UUID, Order> orders;
    private static MyQueue<Order> orderQueue;
    //private static final MyArrayList<OrderItem> orderItems = new MyArrayList<>();


    public static void main(String[] args) {
        initData();
        orderQueue = new MyQueue<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Place order");
            System.out.println("2. Process next order");
            System.out.println("3. View pending orders");
            System.out.println("4. Search order by order code");
            System.out.println("5. View first order");
            System.out.println("6. Sort books in by title");
            System.out.println("7. Sort books in by author");
            System.out.println("8. Sort books in by price");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty. Order cancelled.\n");
                        break;
                    }
                    System.out.print("Enter address: ");
                    String address = sc.nextLine();
                    if (address.isEmpty()) {
                        System.out.println("Address cannot be empty. Order cancelled.\n");
                        break;
                    }
                    MyStack<OrderItem> currentOrderItems = new MyStack<>();
                    while (true) {
                        showAvailableBooks();
                        System.out.print("Enter book id (or press Enter to finish): ");
                        String rawId = sc.nextLine().trim();
                        if (rawId.isBlank()) break;
                        try {
                            int id = Integer.parseInt(rawId);
                            Book book = findBookById(id);
                            if (book == null) {
                                System.out.println("Book id not found. Please try again.");
                                continue; //continue to next iteration
                            }
                            System.out.print("Enter quantity: ");
                            int quantity = Integer.parseInt(sc.nextLine().trim());
                            OrderItem orderItem = new OrderItem(book, quantity);
                            if (quantity < 1) {
                                System.out.println("Quantity must be at least 1. Please try again.");
                                continue; //continue to next iteration
                            }
                            currentOrderItems.push(orderItem);
                            if (!books.isEmpty()) {
                                sortBooksItem(currentOrderItems);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input. Please enter a valid book id.");
                        }
                    }
                    if (books.isEmpty() || name.isBlank() || address.isBlank()) {
                        System.out.println("No books selected. Order cancelled.\n");
                        break;
                    }
                    orderQueue.enqueue(new Order(name, address, currentOrderItems, "PENDING"));
                    System.out.println("✅ Order placed!\n");
                    break;
                case 2:
                    if (!orderQueue.isEmpty()) {
                        System.out.println("Processing: " + orderQueue.poll());
                    } else {
                        System.out.println("No orders to process.\n");
                    }
                    break;
                case 3:
                    System.out.println("----------------------- Pending Orders -----------------------");
                    System.out.println(orderQueue + "\n");
                    System.out.println("--------------------------------------------------------------");
                    System.out.println("Total pending orders: " + orderQueue.size() + "\n");
                    break;
                case 4:
                    System.out.println("Search Order by input order code here: ");
                    orders = new HashMap<>();
                    orderQueue.forEach(order -> {
                        orders.put(order.getOrderCode(), order);
                    });
                    searchOrder();
                    break;
                case 5:
                    System.out.println("First order: " + orderQueue.peek() + "\n");
                    break;
                case 6:
                    sortBooksByTitle();
                    System.out.println();
                    break;
                case 7:
                    sortBooksByAuthor();
                    System.out.println();
                    break;
                case 8:
                    sortBooksByPrice();
                    System.out.println();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.\n");
            }
        }
    }

    public static void searchOrderUsingHashMap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order code to search: ");
        String orderCode = sc.nextLine().trim();
        // Implement search logic here
        try {
            UUID code = UUID.fromString(orderCode);
            Order order = orders.get(code);
            if (order != null) {
                System.out.println("Order found: " + order + "\n");
            } else {
                System.out.println("Order not found.\n");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid order code format.\n");
        }
    }

    public static void searchOrder() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order code to search: ");
        String orderCode = sc.nextLine().trim();
        // Implement search logic here
        try {
            UUID code = UUID.fromString(orderCode);
            for (Order order : orderQueue) {
                if (order.getOrderCode().equals(code)) {
                    System.out.println("Order found: " + order + "\n");
                    return;
                }
            }
            System.out.println("Order not found.\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid order code format.\n");
        }
    }

    public static Book findBookById(int id) {
        return books.get(id);
    }

    public static void showAvailableBooks() {
        System.out.println("Available books:");
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    public static void sortBooksItem(MyStack<OrderItem> books) {
        for (int i = 0; i < books.size() - 1; i++) {
            // Outer loop not change
            for (int j = i + 1; j < books.size(); j++) {
                // take two
                OrderItem itemI = books.get(i);
                OrderItem itemJ = books.get(j);

                // Compare base on title of book
                if (itemI.getBook().getTitle().compareTo(itemJ.getBook().getTitle()) > 0) {
                    // Change position of two OrderItem
                    OrderItem temp = books.get(i);      // Save OrderItem at i through temp vars
                    books.set(i, books.get(j));     // Assign OrderItem at j into i pos
                    books.set(j, temp);             // Assign temp vars (store old OrderItem i) into j
                }
            }
        }
    }

    public static void initData() {
        books = new HashMap<>();
        books.put(1, new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", 10.99));
        books.put(2, new Book(2, "To Kill a Mockingbird", "Harper Lee", 12.99));
        books.put(3, new Book(3, "1984", "George Orwell", 14.99));
        books.put(4, new Book(4, "Pride and Prejudice", "Jane Austen", 9.99));
        books.put(5, new Book(5, "The Catcher in the Rye", "J.D. Salinger", 11.99));
    }

    public static void sortBooksByTitle() {
        MyArrayList<Book> bookList = new MyArrayList<>();
        books.values().forEach(bookList::add);
        Book[] bookArray = new Book[bookList.size()];
        for (int i = 0; i < bookList.size(); i++) {
            bookArray[i] = bookList.get(i);
        }
        MergeSort.sort(bookArray, Comparator.comparing(Book::getTitle));

        System.out.println("Books sorted by author:");
        for (Book b : bookArray) System.out.println(b);
    }

    public static void sortBooksByAuthor() {
        MyArrayList<Book> bookList = new MyArrayList<>();
        books.values().forEach(bookList::add);
        Book[] bookArray = new Book[bookList.size()];
        for (int i = 0; i < bookList.size(); i++) {
            bookArray[i] = bookList.get(i);
        }
        MergeSort.sort(bookArray, Comparator.comparing(Book::getAuthorName));

        System.out.println("Books sorted by author:");
        for (Book b : bookArray) System.out.println(b);
    }

    public static void sortBooksByPrice() {
        MyArrayList<Book> bookList = new MyArrayList<>();
        books.values().forEach(bookList::add);
        Book[] bookArray = new Book[bookList.size()];
        for (int i = 0; i < bookList.size(); i++) {
            bookArray[i] = bookList.get(i);
        }
        MergeSort.sort(bookArray, Comparator.comparingDouble(Book::getPrice));

        System.out.println("Books sorted by price:");
        for (Book b : bookArray) System.out.println(b);
    }

}
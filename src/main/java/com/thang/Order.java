package com.thang;

import java.util.UUID;

public class Order {

    private UUID orderCode = UUID.randomUUID();
    private String customerName;
    private String shippingAddress;
    private MyStack<OrderItem> orderItems;
    private String status;

    public Order(String customerName, String shippingAddress, MyStack<OrderItem> orderItems, String status) {
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
        this.orderItems = orderItems;
        this.status = status;
    }

    public UUID getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(UUID orderCode) {
        this.orderCode = orderCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public MyStack<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(MyStack<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

//    @Override
//    public String toString() {
//        return "Order{" +
//                "orderCode=" + orderCode +
//                ", customerName='" + customerName + '\'' +
//                ", shippingAddress='" + shippingAddress + '\'' +
//                ", orderItems=" + orderItems +
//                ", status='" + status + '\'' +
//                '}';
//    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n").append("Order Code: ").append(orderCode).append("\n")
                .append("Customer : ").append(customerName).append("\n")
                .append("Address  : ").append(shippingAddress).append("\n")
                .append("Status   : ").append(status).append("\n")
                .append("Items    : \n");
        for (int i = 0; i < orderItems.size(); i++) {
            Book item = orderItems.get(i).getBook();
            sb.append("   - ")
                    .append(item.getTitle())
                    .append(" (").append(item.getAuthorName()).append(")")
                    .append(" x").append(orderItems.get(i).getQuantity())
                    .append(" : $").append(item.getPrice() * orderItems.get(i).getQuantity())
                    .append("\n");
        }
        sb.append("====================================================\n");
        return sb.toString();
    }
}

package com.learning.jpa.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "orders")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @CreationTimestamp
    private Date createdDate;

    @UpdateTimestamp
    private Date lastUpdatedDate;

    private String orderTrackingNumber;
    private double price;
    private  int quantity;
private  String status;

    public Orders(int id, Date createdDate, Date lastUpdatedDate, String orderTrackingNumber, double price, int quantity, String status, Address billingAddress) {
        this.id = id;
        this.createdDate = createdDate;
        this.lastUpdatedDate = lastUpdatedDate;
        this.orderTrackingNumber = orderTrackingNumber;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
        this.billingAddress = billingAddress;
    }

    //unidirectional
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="billing_address_id",referencedColumnName = "id")
    private Address billingAddress;


    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id",referencedColumnName = "id")
private Set<OrderItem> orderItemSet = new HashSet<>();

    public Set<OrderItem> getOrderItemSet() {
        return orderItemSet;
    }

    public void setOrderItemSet(Set<OrderItem> orderItemSet) {
        this.orderItemSet = orderItemSet;
    }

    public String getStatus() {
        return status;
    }
public double getTotalAmount(){

        double amount=0;
        for (OrderItem orderItem:this.orderItemSet){
            amount+=amount+(orderItem.getProduct().getPrice());
        }
        return amount;
}
    public void setStatus(String status) {
        this.status = status;
    }

    public Orders() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getLastUpdatedDate() {
        return lastUpdatedDate;
    }

    public void setLastUpdatedDate(Date lastUpdatedDate) {
        this.lastUpdatedDate = lastUpdatedDate;
    }

    public String getOrderTrackingNumber() {
        return orderTrackingNumber;
    }

    public void setOrderTrackingNumber(String orderTrackingNumber) {
        this.orderTrackingNumber = orderTrackingNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Address getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(Address billingAddress) {
        this.billingAddress = billingAddress;
    }

    @Override
    public String toString() {
        return "Orders{" +
                "id=" + id +
                ", createdDate=" + createdDate +
                ", lastUpdatedDate=" + lastUpdatedDate +
                ", orderTrackingNumber='" + orderTrackingNumber + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", status='" + status + '\'' +
                ", billingAddress=" + billingAddress +
                '}';
    }
}

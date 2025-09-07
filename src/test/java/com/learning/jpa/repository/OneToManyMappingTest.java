package com.learning.jpa.repository;

import com.learning.jpa.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class OneToManyMappingTest {
    @Autowired
    private   OrdersRepository ordersRepository;
    @Autowired
    private   ProductRepository productRepository;

    @Autowired
    private  OrderItemRepo orderItemRepo;
    //save orders and orderItem
    @Test
    public  void saveOrder(){
        Product pr1 = new Product();
        pr1.setName("laptop");
        pr1.setDescription("i5 _7th generation");
        pr1.setSku("1234567ASDFG");
        pr1.setPrice(45389);
        pr1.setActive(true);
        pr1.setImageUrl("product15.jpg");
        Product pr2 = new Product();
        pr2.setName("Mac");
        pr2.setDescription("i57_7th generation");
        pr2.setSku("123456SDFG");
        pr2.setPrice(355636);
        pr2.setActive(true);
        pr2.setImageUrl("product156.jpg");
        productRepository.saveAll(List.of(pr1,pr2));
//
//        Orders orders= new Orders();
//        orders.setOrderTrackingNumber("123456ASD");
//        orders.setQuantity(5);
//        orders.setStatus("In Progress");
//        orders.setPrice(1123.0);
//
//        Address address = new Address();
//        address.setCity("Pune");
//        address.setCountry("India");
//        address.setState("Maharastra");
//        address.setZipCode("411047");
//
//        orders.setBillingAddress(address);
//
//
//
//        //create orderItem
//        OrderItem orderItem1= new OrderItem();
//        orderItem1.setProduct(productRepository.findById(1L).get());
//        orderItem1.setQuantity(2);
//        orderItem1.setPrice(orderItem1.getProduct().getPrice()*2);
//        orderItem1.setImageUrl("image1.png");
//orderItemRepo.save(orderItem1);
//        OrderItem orderItem2= new OrderItem();
//        orderItem2.setProduct(productRepository.findById(2L).get());
//        orderItem2.setQuantity(2);
//        orderItem2.setPrice(orderItem2.getProduct().getPrice()*2);
//        orderItemRepo.save(orderItem1);
//        orderItem2.setImageUrl("image2.png");
//        orders.getOrderItemSet().addAll(List.of(orderItem1,orderItem2));
//        orders.setPrice(orders.getTotalAmount());
//        orders.setQuantity(2);
//        ordersRepository.save(orders);

    }
}

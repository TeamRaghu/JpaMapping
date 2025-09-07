package com.learning.jpa.repository;

import com.learning.jpa.model.Address;
import com.learning.jpa.model.Orders;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class OntoOneUnidirectionalMappingTest {

    @Autowired OrdersRepository ordersRepository;

    @Test
    void saveOrderMethod(){
        Orders orders= new Orders();
        orders.setOrderTrackingNumber("123456ASD");
        orders.setQuantity(5);
        orders.setStatus("In Progress");
        orders.setPrice(1123.0);

        Address address = new Address();
        address.setCity("Pune");
        address.setCountry("India");
        address.setState("Maharastra");
        address.setZipCode("411047");

        orders.setBillingAddress(address);
        ordersRepository.save(orders);
        ordersRepository.delete(orders);
    }

}

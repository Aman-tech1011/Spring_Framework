package org.aman;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    @Autowired
    OrderService orderService;
//    public PaymentService(OrderService orderService){
//        this.orderService=orderService;
//    }
    public void pay(){
        orderService.details();
        System.out.println("Paymnet Done");
    }
}

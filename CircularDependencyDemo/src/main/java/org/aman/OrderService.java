package org.aman;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    @Autowired
    PaymentService paymentService;

//    public OrderService(PaymentService paymentService){
//        this.paymentService=paymentService;
//    }
    public void order(){
        paymentService.pay();
        System.out.println("Order Placed");
    }
    public void details(){
        System.out.println("Products details");
    }
}

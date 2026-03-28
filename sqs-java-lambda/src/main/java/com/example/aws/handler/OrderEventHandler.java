package com.example.aws.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.example.aws.model.Order;

public class OrderEventHandler implements RequestHandler<Order, String> {

    //public record Order(String orderId, double amount, String item) {}

//    @Override
//    public String handleRequest(OrderEventHandler.Order order, Context context) {
//
//        System.out.println("This is java maven aws project");
//
//        System.out.println("OrderId: "+order.orderId());
//
//        System.out.println("hello");
//
//        System.out.println("Order"+ order)
//        return "Success";
//    }

    @Override
    public String handleRequest(Order order, Context context) {
        System.out.println("Order"+ order.getOrderId());
        return "";
    }
}

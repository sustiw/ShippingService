package com.depop.shipping.strategy;

import com.depop.shipping.ShippingStatus;

public class DTDStrategy implements ShippingCostStrategy,ShippingStatusStrategy {
    @Override
    public double getShippingCost(double weight) {
        double cost = weight * 2.00;
        System.out.println("item delivered with DTD with code : " +cost);
        return cost;
    }

    @Override
    public ShippingStatus getShippingStatus(long shippingItem) {

        //TO DO  get shipping status forcurrent Item from shipping service
        System.out.println("current status of item :"+ShippingStatus.DELIVERED);
        return ShippingStatus.DELIVERED;
    }

    @Override
    public String getShippingServiceName() {
        return "DTD";

    }
}

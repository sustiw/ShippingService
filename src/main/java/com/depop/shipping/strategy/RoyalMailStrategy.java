package com.depop.shipping.strategy;

import com.depop.shipping.ShippingStatus;

public class RoyalMailStrategy implements ShippingCostStrategy,ShippingStatusStrategy {
    @Override
    public double getShippingCost(double weight) {
        double cost = weight * 1.25;
        System.out.println("item delivered with RoyalMail with code : "+cost);
        return cost;
    }

    @Override
    public ShippingStatus getShippingStatus(long shippingItem) {

        //TO DO  get shipping status forcurrent Item from shipping service
        System.out.println("current status of item :"+ShippingStatus.SHIPPED);
        return ShippingStatus.SHIPPED;
    }

    @Override
    public String getShippingServiceName() {
      return "Royal Mail";

    }


}

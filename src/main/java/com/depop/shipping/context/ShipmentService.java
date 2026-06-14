package com.depop.shipping.context;

import com.depop.shipping.ShippingStatus;
import com.depop.shipping.strategy.ShippingCostStrategy;
import com.depop.shipping.strategy.ShippingStatusStrategy;

public class ShipmentService {

    private ShippingCostStrategy shippingCostStrategy;
    private ShippingStatusStrategy shippingStatusStrategy;
    public void setShippingStrategy(ShippingCostStrategy shippingCostStrategy,ShippingStatusStrategy shippingStatusStrategy) {
        this.shippingCostStrategy = shippingCostStrategy;
        this.shippingStatusStrategy=shippingStatusStrategy;
    }


    public double calculateShippingCalculation(double weight) {
        if (null == shippingCostStrategy) {
            throw new IllegalStateException("no service has been selected");
        }


        System.out.println("calculating Shipping cost using :" + shippingCostStrategy.getShippingServiceName());
        double cost = shippingCostStrategy.getShippingCost(weight);
        return cost;
    }

    public ShippingStatus getShippigStatus(long itemId) {
        if (null == shippingCostStrategy) {
            throw new IllegalStateException("no service has been selected");
        }


        System.out.println("getting Shipping status using :" + shippingCostStrategy.getShippingServiceName());
        return shippingStatusStrategy.getShippingStatus(itemId);

    }


}

package com.depop.shipping.strategy;

import com.depop.shipping.ShippingStatus;

public interface ShippingCostStrategy {

    public double getShippingCost(double weight);


    public String getShippingServiceName();

}

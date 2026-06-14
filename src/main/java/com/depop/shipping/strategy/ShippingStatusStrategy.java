package com.depop.shipping.strategy;

import com.depop.shipping.ShippingStatus;

public interface ShippingStatusStrategy {


    public ShippingStatus getShippingStatus(long shippingItem);


    public String getShippingServiceName();

}

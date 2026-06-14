package com.depop.shipping;

import com.depop.shipping.context.ShipmentService;
import com.depop.shipping.strategy.DTDStrategy;
import com.depop.shipping.strategy.RoyalMailStrategy;

public class ShipmentManager {

    public static void main(String[] args) {

        ShipmentService shipmentService= new ShipmentService();


        shipmentService.setShippingStrategy(new DTDStrategy(),new DTDStrategy());

        double shipmentCost= shipmentService.calculateShippingCalculation( 5.0);
        ShippingStatus status= shipmentService.getShippigstatus(1000l);




    }
}

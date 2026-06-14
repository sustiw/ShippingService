package com.depop.shipping;

import com.depop.shipping.context.ShipmentService;
import com.depop.shipping.strategy.DTDStrategy;
import com.depop.shipping.strategy.RoyalMailStrategy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestShipmentService {

    ShipmentService shipmentService;

    @BeforeEach
    void setUp() {

        shipmentService = new ShipmentService();
    }

    @Test
    public void testShipmentCalculationUsingRoyal() {
        shipmentService.setShippingStrategy(new RoyalMailStrategy(),new RoyalMailStrategy());
        double cost = shipmentService.calculateShippingCalculation(5.0);
        ShippingStatus status = shipmentService.getShippigStatus(1000l);

        Assertions.assertEquals(6.25,cost);
        Assertions.assertEquals("SHIPPED",status.toString());

    }



    @Test
    public void testShipmentCalculationUsingDTD() {
        shipmentService.setShippingStrategy(new DTDStrategy(),new DTDStrategy());
        double cost = shipmentService.calculateShippingCalculation(5.0);
        ShippingStatus status = shipmentService.getShippigStatus(1000l);

        Assertions.assertEquals(10.0,cost);
        Assertions.assertEquals("DELIVERED",status.toString());

    }
}

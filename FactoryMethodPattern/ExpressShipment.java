package FactoryMethodPattern;

public class ExpressShipment  implements Shipment{
    /**
     * Concreate Product: การจัดส่งแบบด่วน
     */
    @Override
    public String getInfo() {
       return "Express Delivery";
    }

    @Override
    public double getCost() {
        return 150.0;
    }
    
}

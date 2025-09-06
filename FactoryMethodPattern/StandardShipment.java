package FactoryMethodPattern;
/**
 * Concreate Product: การจัดส่งแบบมาตรฐาน
 */
public class StandardShipment implements Shipment{
    /**
     * Concrete Product: การจัดส่งแบบมาตรฐาน
     */
    @Override
    public String getInfo() {
        return "Standard Delivery";
    }

    @Override
    public double getCost() {
        return 50.0;
    }
    
}

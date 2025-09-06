package DecoratorPattern;
import FactoryMethodPattern.Shipment;
/**
 * Abtract Decorator: สำหรับห่อหุ้ม Shipment1
 */
public abstract class ShipmentDecorator implements Shipment{
    protected Shipment wrappedShipment;

    public ShipmentDecorator(Shipment wrappedShipment){
        this.wrappedShipment = wrappedShipment;
    }

    public String getInfo(){
        return wrappedShipment.getInfo();
    }

    public double getCost(){
        return wrappedShipment.getCost();
    }
}

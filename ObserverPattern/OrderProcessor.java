package ObserverPattern;
import java.util.*;
import DataModels.Order;
/**
 * Subject (Publisher) ที่แจ้งข่าว
 */
public class OrderProcessor {
    private final List<OrderObserver>observers = new ArrayList<>();
    public void register(OrderObserver observer){
        observers.add(observer);
    }
    public void unregister(OrderObserver observer){
        observers.remove(observer);
    }
    public void notifyObserver(Order order){
        for (OrderObserver observer : observers) {
            observer.update(order);
        }
    }
    public void processOrder(Order order){
        System.out.println("\nProcessing order "+order.orderId()+"...");
        //...ตรรกะประมวลคำสั่งอื่นๆ...
        System.out.println("\nOrder processed successfully.");
        
        //แจ้งเตือนผู้ติดตามทั้งหมด
        notifyObserver(order);
    }
}

package ObserverPattern;
import DataModels.Order;
/**
 * Concreate Observer: ระบบส่งอีเมล
 */
public class EmailService implements OrderObserver{

    @Override
    public void update(Order order) {
        System.out.println("[Email Service] Confirmation email sent to"+order.customerEmail()+" for: "+order.orderId());
    }
    
}

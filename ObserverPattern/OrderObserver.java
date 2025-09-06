package ObserverPattern;
import DataModels.Order;

public interface OrderObserver {
    /**
     * Interface(Observer): สำหรับผู้สังเกตการณ์
     */
    public interface OrderObservers {
        public void update(Order order);
    }

    void update(Order order);
    
}

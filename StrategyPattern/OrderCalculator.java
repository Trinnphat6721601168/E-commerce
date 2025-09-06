package StrategyPattern;
import DataModels.Order;
/**
 * รับกลยุทธ์เข้าไปคำนวนราคาสุดท้าย
 */
public class OrderCalculator {
    public double calculatorFinalPrice(Order order, DiscountStrategy strategy){
        return strategy.applyDiscount(order);
    }
}

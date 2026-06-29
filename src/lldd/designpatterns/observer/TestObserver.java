package lldd.designpatterns.observer;

import java.util.ArrayList;
import java.util.List;

public class TestObserver {

    public static void main(String[] args) {

    }
}

interface OrderObserver {
    void onOrderCreated(Order order);
}

class OrderService {
    List<OrderObserver> observers = new ArrayList<>();

    void register(OrderObserver orderObserver) {
        observers.add(orderObserver);
    }

    void unregister(OrderObserver orderObserver) {
        observers.remove(orderObserver);
    }

    void createOrder() {
        System.out.println("Order Created");
        notifyObservers(new Order());
    }

    private void notifyObservers(Order order) {
        observers.forEach(observer -> {
            try {
                observer.onOrderCreated(order);
            } catch (Exception ex) {
                System.out.println("error occured");
            }
        });
    }

}

class Order {
    String orderId;
    double amount;
}

class InventoryService implements OrderObserver {

    @Override
    public void onOrderCreated(Order order) {
        System.out.println("Inventory updated");
    }
}

class EmailService implements OrderObserver {

    @Override
    public void onOrderCreated(Order order) {
        System.out.println("Email Sent");
    }
}
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
class Order {
    @Id
    private int id;
    private String productName;
    protected int productQuantity;
    protected BigDecimal productPrice;

    protected Order(){}

    public Order(int id, String productName, int productQuantity, BigDecimal productPrice) {
        if(id <= 0){
            throw new IllegalArgumentException("Enter a valid Id");
        }
        if(productQuantity <= 0) {
            throw new IllegalArgumentException("Product quantity must be greater than zero");
        }
        if (productPrice.compareTo(BigDecimal.ZERO) <= 0) {
    throw new IllegalArgumentException("Product price must be greater than zero");
}
        if(productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        this.id = id;
        this.productName = productName;
        this.productQuantity = productQuantity;
        this.productPrice = productPrice;
    }
}

class OrderCalculator {
    public static BigDecimal calculateTotal(Order order) {
        return new BigDecimal(order.productQuantity).multiply(order.productPrice);
    }
}

interface PaymentProcessor {
    void pay(double amount);
}

class UPIPayment implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        System.out.println("UPI payment done");
    }
}

class CreditCardPayment implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        System.out.println("Credit card payment done");
    }
}

interface NotificationSender {
    void send(String message);
}

class EmailNotification implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("Email notification sent: " + message);
    }
}

class SMSNotification implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("SMS notification sent: " + message);
    }
}

interface OrderRepository extends JpaRepository<Order, Integer> {
}

public class OrderService {
    private final PaymentProcessor paymentProcessor;
    private final NotificationSender notificationSender;
    private final OrderRepository orderRepository;
    private final OrderCalculator orderCalculator;

    public OrderService(PaymentProcessor paymentProcessor, NotificationSender notificationSender, OrderRepository orderRepository, OrderCalculator orderCalculator) {
        this.paymentProcessor = paymentProcessor;
        this.notificationSender = notificationSender;
        this.orderRepository = orderRepository;
        this.orderCalculator = orderCalculator;
    }

    public void processOrder(Order order) {
        BigDecimal orderTotal = OrderCalculator.calculateTotal(order);
        paymentProcessor.pay(orderTotal.doubleValue());
        orderRepository.save(order);
        notificationSender.send("Order processed successfully");
    }

}
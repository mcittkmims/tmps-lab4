# Behavioral Design Patterns

## Author: Adrian Vremere

----

## Objectives

* Study and implement behavioral design patterns in a small Java project.
* Choose a domain (shop checkout system) and apply appropriate behavioral mechanisms.
* Implement at least three behavioral patterns and explain their usage in the codebase.

----

## Used Design Patterns

* Observer
* Strategy
* Chain of Responsibility

----

## Implementation

This project implements a shop checkout system that processes orders through validation pipelines, calculates dynamic pricing, and notifies listeners of status changes. Below are the actual code snippets from the project for each implemented behavioral pattern followed by a couple of sentences describing what I did in the code (no general theory).

### 1) Observer — `Order` with `ConsoleObserver` and `FileObserver`

`Order` (notification mechanism):

```java
private final List<OrderObserver> observers = new ArrayList<>();

public void addObserver(OrderObserver observer) {
    observers.add(observer);
}

public void setStatus(OrderStatus newStatus) {
    OrderStatus oldStatus = this.status;
    this.status = newStatus;
    notifyObservers(oldStatus, newStatus);
}

private void notifyObservers(OrderStatus oldStatus, OrderStatus newStatus) {
    for (OrderObserver observer : observers) {
        observer.onStatusChanged(this, oldStatus, newStatus);
    }
}
```

`ConsoleObserver` (concrete observer):

```java
public class ConsoleObserver implements OrderObserver {
    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("[CONSOLE] Order Status Changed");
        System.out.println("  Order ID: " + order.getId());
        System.out.println("  Customer: " + order.getCustomerName());
        System.out.println("  Status: " + oldStatus + " → " + newStatus);
        System.out.println("  Amount: $" + order.getFinalAmount());
        System.out.println("═══════════════════════════════════════");
    }
}
```

I implemented the Observer pattern by having `Order` maintain a list of `OrderObserver` instances and notify them whenever the order status changes via `setStatus()`. Two concrete observers—`ConsoleObserver` for console output and `FileObserver` for logging to a file—receive real-time notifications of all status transitions, enabling decoupled monitoring and audit trails.

### 2) Strategy — `PricingStrategy` with multiple implementations

`PricingStrategy` (interface):

```java
public interface PricingStrategy {
    double calculateTotal(double baseAmount);
}
```

`BlackFridayStrategy` (concrete strategy):

```java
public class BlackFridayStrategy implements PricingStrategy {
    @Override
    public double calculateTotal(double baseAmount) {
        double discounted = baseAmount * 0.8;
        return Math.max(discounted - 5.0, 0.0);
    }
}
```

`PercentageDiscountStrategy` (concrete strategy):

```java
public class PercentageDiscountStrategy implements PricingStrategy {
    private final double percent;

    public PercentageDiscountStrategy(double percent) {
        this.percent = percent;
    }

    @Override
    public double calculateTotal(double baseAmount) {
        return baseAmount * (1.0 - percent);
    }
}
```

I defined a `PricingStrategy` interface that encapsulates the pricing algorithm, allowing runtime selection of different discount strategies. Concrete implementations like `BlackFridayStrategy` (20% off plus $5 flat discount) and `PercentageDiscountStrategy` (configurable percentage discount) can be swapped dynamically based on business rules, promotional periods, or customer types without modifying the order processing logic.

### 3) Chain of Responsibility — `OrderHandler` pipeline

`OrderHandler` (abstract handler):

```java
public abstract class OrderHandler implements Handler {
    private Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public void handle(Order order) {
        boolean shouldContinue = process(order);
        if (shouldContinue && next != null) {
            next.handle(order);
        }
    }

    protected abstract boolean process(Order order);
}
```

`StockCheckHandler` (concrete handler with randomization):

```java
public class StockCheckHandler extends OrderHandler {
    private final Random random = new Random();

    @Override
    protected boolean process(Order order) {
        System.out.println("[StockCheck] Checking stock for order " + order.getId());

        boolean inStock = random.nextDouble() > 0.2; // 80% success rate

        if (!inStock) {
            System.out.println("[StockCheck] OUT OF STOCK. Failing order.");
            order.setStatus(OrderStatus.FAILED);
            return false; // stop chain
        }

        System.out.println("[StockCheck] Stock OK.");
        order.setStatus(OrderStatus.VALIDATED);
        return true; // continue
    }
}
```

Usage in `Main`:

```java
Handler stockCheck = new StockCheckHandler();
Handler paymentHandler = new PaymentHandler();
Handler completionHandler = new CompletionHandler();

stockCheck
    .setNext(discountHandler)
    .setNext(paymentHandler)
    .setNext(completionHandler);

stockCheck.handle(order);
```

I implemented Chain of Responsibility by creating an abstract `OrderHandler` that defines the chain structure and delegates actual processing to `process()` in concrete handlers. Each handler (stock check, payment, completion) processes the order sequentially, with the ability to stop the chain by returning `false` if validation fails. The handlers include realistic randomization—`StockCheckHandler` has an 80% success rate and `PaymentHandler` has an 85% success rate—simulating real-world scenarios where orders may fail at different stages.

----

## Conclusions

* The project implements the requested patterns in code: an observer mechanism (`Order` with `ConsoleObserver` and `FileObserver`) for event notifications, a strategy family (`PricingStrategy` implementations) for flexible pricing, and a chain of responsibility (`OrderHandler` hierarchy) for sequential order validation.
* Working on these patterns made the order processing flow explicit and extensible. The Observer pattern enables adding new notification channels without modifying the `Order` class, the Strategy pattern allows introducing new discount schemes without touching core logic, and the Chain of Responsibility keeps validation steps independent and reusable.
* The implementation prioritizes clarity and demonstrability for the lab. Practical improvements for production code include adding thread safety to the observer list, implementing a more sophisticated pricing engine with strategy composition, enhancing error handling in the chain with custom exceptions, and adding comprehensive unit tests for each handler's success and failure paths.
* Possible future extensions: introduce a Command pattern to support order reversal/cancellation, add a Memento pattern for order state history tracking, implement a Template Method for common handler preprocessing steps, or add integration tests that verify the complete pipeline with various discount and failure scenarios.

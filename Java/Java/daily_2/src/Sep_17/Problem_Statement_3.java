
//	You have a list of Order objects where each order contains a list of OrderItem objects.
//	Each OrderItem has the following properties:
//		itemId (String)
//		quantity (int)
//		price (BigDecimal)
//	Implement a method calculateOrderTotals(List<Order> orders)
//	which returns a map where the key is the orderId and the value is the total price of that order.
//	The total price is calculated as the sum of quantity * price for each OrderItem in the order


package Sep_17;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;


class OrderItem {

    private String itemId;
    private int quantity;
    private BigDecimal price;

    // Constructor
    public OrderItem(String itemId, int quantity, BigDecimal price) {

        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters
    public String getId() { 
    	return itemId; 
    }
    
    public int getQuantity() { 
    	return quantity; 
    }
    
    public BigDecimal getUnitPrice() { 
    	return price; 
    }
}

class SalesOrder {

    private String itemId;
    private List<OrderItem> components;

    public SalesOrder(String itemId, List<OrderItem> components) {

        this.itemId = itemId;
        this.components = components;
    }

    public String getId() { 
    	return itemId; 
    }
    
    public List<OrderItem> getComponents() { 
    	return components; 
    }
}

 

public class Problem_Statement_3 {

    public static Map<String, BigDecimal> computeOrderTotals(List<SalesOrder> orders) {

        return orders.stream()
        		.collect(Collectors.toMap(SalesOrder::getId,order -> order.getComponents().stream()
        							.map(component -> component.getUnitPrice().multiply(BigDecimal.valueOf(component.getQuantity())))
        							.reduce(BigDecimal.ZERO, BigDecimal::add)
                     ));
    }

    public static void main(String[] args) {

        OrderItem component1 = new OrderItem("I1", 2, new BigDecimal("25.00"));
        OrderItem component2 = new OrderItem("I2", 1, new BigDecimal("75.00"));
        OrderItem component3 = new OrderItem("I3", 3, new BigDecimal("50.00"));

        List<SalesOrder> orders = Arrays.asList(
            new SalesOrder("O1", Arrays.asList(component1, component2)),
            new SalesOrder("O2", Arrays.asList(component3))
        );

        Map<String, BigDecimal> orderTotals = computeOrderTotals(orders);
        System.out.println("Order Totals: " + orderTotals);
    }
}

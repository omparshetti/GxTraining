
//	You are given a list of objects where each object represents an Order with the following properties:
//		orderId (String): A unique identifier for the order.
//		customerId (String): The ID of the customer who placed the order.
//		orderDate (LocalDate): The date the order was placed.
//		amount (BigDecimal): The total amount of the order.
//	Your task is to implement a method that processes this list of Order objects and
//	returns a summary report with the following requirements:
//		Total Orders Per Customer: A map where the key is the customerId and 
//		the value is the total number of orders placed by that customer.
//		Total Amount Per Customer: A map where the key is the customerId and 
//		the value is the total amount of all orders placed by that customer.
//		Most Recent Order Per Customer: A map where the key is the customerId and 
//		the value is the most recent Order placed by that customer.
//		Highest Order Amount Per Month: A map where the key is the month (in the format YYYY-MM) and 
//		the value is the highest amount of orders placed in that month.

package Sep_17;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

// Define the Order class
class Order {

	private String orderId;
	private String customerId;
	private LocalDate orderDate;
	private BigDecimal amount;

	// Constructor
	public Order(String orderId, String customerId, LocalDate orderDate, BigDecimal amount) {

		this.orderId = orderId;
		this.customerId = customerId;
		this.orderDate = orderDate;
		this.amount = amount;
	}

	// Getters
	public String getId() {
		return orderId;
	}
	
	public String getCustomerId() {
		return customerId;
	}

	public LocalDate getDate() {
		return orderDate;
	}

	public BigDecimal getTotalAmount() {
		return amount;
	}

}

public class Problem_Statement_1 {

	// Get order count per customer
	public static Map<String, Integer> getOrder(List<Order> orders) {
		
		return orders.stream()
				.collect(Collectors.toMap(Order::getCustomerId, o -> 1, Integer::sum));
	}
	
	// Get total amount spent per customer
	public static Map<String, BigDecimal> getTotalAmount(List<Order> orders) {

		return orders.stream()
				.collect(Collectors.toMap(Order::getCustomerId, Order::getTotalAmount, BigDecimal::add));
	}

	// Get most recent order per customer
	public static Map<String, Order> getRecentOrder(List<Order> orders) {

		return orders.stream()
				.collect(Collectors.toMap(Order::getCustomerId, o -> o,
				(existing, newOrder) -> newOrder.getDate().isAfter(existing.getDate()) ? newOrder : existing));
	}

	// Get highest order amount per month
	public static Map<String, BigDecimal> getHighestOrderAmnt(List<Order> orders) {

		return orders.stream().collect(
				Collectors.toMap(o -> o.getDate().toString().substring(0, 7), Order::getTotalAmount, BigDecimal::max));
	}


	public static void main(String[] args) {

		// Sample orders
		List<Order> orders = Arrays.asList(
				new Order("Order1", "Customer1", LocalDate.of(2024, 1, 10), new BigDecimal("100.00")),
				new Order("Order2", "Customer1", LocalDate.of(2024, 1, 20), new BigDecimal("150.00")),
				new Order("Order3", "Customer2", LocalDate.of(2024, 2, 15), new BigDecimal("200.00")),
				new Order("Order4", "Customer2", LocalDate.of(2024, 2, 25), new BigDecimal("250.00")),
				new Order("Order5", "Customer1", LocalDate.of(2024, 3, 5), new BigDecimal("300.00"))
		);

		// Print results
		System.out.println("Order Count by Client: " + getOrder(orders));
		System.out.println("Total Amount by Client: " + getTotalAmount(orders));
		System.out.println("Most Recent Order by Client: " + getRecentOrder(orders));
		System.out.println("Highest Order Amount by Month: " + getHighestOrderAmnt(orders));
	}
}

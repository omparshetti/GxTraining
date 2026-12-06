//
////	You are given a list of objects where each object represents an Order with the following properties:
////		orderId (String): A unique identifier for the order.
////		customerId (String): The ID of the customer who placed the order.
////		orderDate (LocalDate): The date the order was placed.
////		amount (BigDecimal): The total amount of the order.
////	Your task is to implement a method that processes this list of Order objects and
////	returns a summary report with the following requirements:
////		Total Orders Per Customer: A map where the key is the customerId and 
////		the value is the total number of orders placed by that customer.
////		Total Amount Per Customer: A map where the key is the customerId and 
////		the value is the total amount of all orders placed by that customer.
////		Most Recent Order Per Customer: A map where the key is the customerId and 
////		the value is the most recent Order placed by that customer.
////		Highest Order Amount Per Month: A map where the key is the month (in the format YYYY-MM) and 
////		the value is the highest amount of orders placed in that month.
//
//package Sep_20;
//
//import java.awt.RenderingHints.Key;
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//class Order {
//	String orderId;
//	String customerId;
//	LocalDate orderDate;
//	BigDecimal amount;
//
//	public Order(String orderId, String customerId, LocalDate orderDate, BigDecimal amount) {
//		this.orderId = orderId;
//		this.customerId = customerId;
//		this.orderDate = orderDate;
//		this.amount = amount;
//	}
//	
//	public String getOrderId() {
//		return orderId;
//	}
//	
//	public String getCustomerId() {
//		return customerId;
//	}
//	
//	public LocalDate getOrderdate() {
//		return orderDate;
//	}
//	
//	public BigDecimal getAmount() {
//		return amount;
//	}
//	
//	public String toString() {
//		return orderId + customerId + orderDate + amount ;
//	}
//}
//
//public class Main4 {
//
//	public static void main(String[] args) {
//		
//		List<Order> orders = Arrays.asList(
//				new Order("Order1","Customer1",LocalDate.of(2024, 02, 26),new BigDecimal("100.00")),
//				new Order("Order2","Customer2",LocalDate.of(2024, 03, 22),new BigDecimal("200.00")),
//				new Order("Order3","Customer3",LocalDate.of(2024, 04, 23),new BigDecimal("300.00")),
//				new Order("Order4","Customer4",LocalDate.of(2024, 05, 24),new BigDecimal("400.00")),
//				new Order("Order5","Customer5",LocalDate.of(2024, 06, 25),new BigDecimal("500.00"))
//				);
//		
//		System.out.println("Total Orders Per Customer : " + getTotalOrdersPerCustomer(orders));
//		getTotalAmountPerCustomer(orders);
//		mostRecentOrderPerCustomer(orders);
//		highestOrderAmountPerMonth(orders);
//
//	}
//	
//	private static Map<String, Integer> getTotalOrdersPerCustomer(List<Order> orders) {
//		
//		return orders.stream()
//				.collect(Collectors.toMap(Order::getCustomerId, o -> 1, Integer::sum));
//	}
//	
//	private static Map<String, BigDecimal> getTotalAmountPerCustomer(List<Order> orders) {
//		return orders.stream()
//				.collect(Collectors.toMap(Order::getCustomerId, Order::getAmount, BigDecimal::add));
//	}
//	
//	private static Map<String, Integer> mostRecentOrderPerCustomer(List<Order> orders) {
//		return orders.stream()
//				.collect(Collectors.toMap(Order::getCustomerId, ));
//		
//	}
//
//	private static Map<String, Integer> highestOrderAmountPerMonth(List<Order> orders) {
//		
//		Map<String, Integer> highestOrder = new HashMap<String, Integer>();
//	
//		
//		
//		return null;
//		
//	}
//
//
//
//
//
//
//
//}

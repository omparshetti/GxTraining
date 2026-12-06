/*
Question 1: You are tasked with designing and implementing a Restaurant Order System that 
handles multiple customers placing and canceling orders concurrently. 
The system should handle concurrent access and ensure thread safety using multithreading in Java.

Scenario:

The system should support the following:

An OrderSystem class where multiple customers can place and cancel orders.
Multiple customers (customers) should be able to place or cancel orders at the same time.
If a customer tries to cancel an order that doesn't exist, it should handle the case gracefully.
Demonstrate the use of multithreading where each customer performs a transaction concurrently.
Steps to Implement:

OrderSystem Class: This class will hold the list of orders. 
We will make the methods for placing and canceling orders synchronized to ensure thread safety.
CustomerTask Class: Each CustomerTask simulates a customer who either places or cancels an order. 
It implements the Runnable interface so that it can be executed by a thread.
Main Class: This class creates multiple customers, each simulating a customer. 
After all customers are complete, the final state of the orders will be displayed. 

*/

package Assesment1_1Oct;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class OrderSystem{
	
	private List<String> orders = new ArrayList<String>();
	
	public synchronized void placeOrder(String order) {
		orders.add(order);
		System.out.println("Your Order is Successfully Placed!");
	}
	
	public synchronized void cancellOrder(String order) {
		if(orders.remove(order)) {
			System.out.println("Your Order is Cancelled Successfully!");
		} 
		else {
			System.out.println("Your Order is not Found!");
		}
	}
	
	public synchronized void displayOrders() {
		
		System.out.print("Your Order list is : ");
		
		for (String string : orders) {
			System.out.print(" " + string);
		}
		
	}
}

class CustomerTask implements Runnable{

    private OrderSystem orderSystem;
    private String order;
    private boolean placeOrder;

    public CustomerTask(OrderSystem orderSystem, String order, boolean placeOrder) {
        this.orderSystem = orderSystem;
        this.order = order;
        this.placeOrder = placeOrder;
    }
    
	@Override
	public void run() {
		
		if (placeOrder) {
			orderSystem.placeOrder(order);
		} else {
			orderSystem.cancellOrder(order);
		}
		
	}
	
}

public class Question1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		OrderSystem orderSystem = new OrderSystem();
		
		
//		// Creating customers 
        Thread customer1 = new Thread(new CustomerTask(orderSystem, "Dosa", true));
        Thread customer2 = new Thread(new CustomerTask(orderSystem, "Idli", true));
        Thread customer3 = new Thread(new CustomerTask(orderSystem, "Chatni Pav", true));
        Thread customer4 = new Thread(new CustomerTask(orderSystem, "Dose", false));
        Thread customer5 = new Thread(new CustomerTask(orderSystem, "Pohe", true));
        Thread customer6 = new Thread(new CustomerTask(orderSystem, "Chatni Pav", false));

//        // Start customer threads
        customer1.start();
        customer2.start();
        customer3.start();
        customer4.start();
        customer5.start();
        customer6.start();
        
        try {
            customer1.join();
            customer2.join();
            customer3.join();
            customer4.join();
            customer5.join();
            customer6.join();
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

	
    	orderSystem.displayOrders();
		
  	
    	
//		Tried in the Dynamic way
    	
    	
//		 System.out.println("Enter number of customers :");
//	        int numberOfCustomers = sc.nextInt();
//	        sc.nextLine(); 
//
//	        Thread[] customers = new Thread[numberOfCustomers];
//
//	        for(int i=0; i<customers.length; i++) {
//	        	
//	        	System.out.println("Enter choice for Customer " + (i+1) + " : 1.Place order 2.Cancell Order");
//	        	int customerChoice = sc.nextInt();
//	        	
//	        	switch (customerChoice) {
//				case 1 :
//
//	        		while (customerChoice == 1) {
//	        			System.out.print("Enter Your Order : ");
//		    			String order = sc.next();
//		    			
//		    			customers[i] = new Thread(new CustomerTask(orderSystem, order, true));
//		    			
//		    			System.out.println("Do you want to place another order? 1.Yes 2.No");
//		    			customerChoice = sc.nextInt();
//					}
//	        		
//					break;
//
//				case 2 :
//					System.out.print("Enter Order to cancell : ");
//	    			String order = sc.next();
//	        		customers[i] = new Thread(new CustomerTask(orderSystem, order, false));
//	        		break;
//				
//				default:
//					
//					System.out.println("Enter valid Choice!");
//					break;
//				}
//	        	
//	        	
//		       
//	        }
//	        
//	        for (Thread thread : customers) {
//	            thread.start();
//	        }
//
//	        for (Thread thread : customers) {
//	        	
//	        	try {
//					thread.join();
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//	        }
//	        
//			orderSystem.displayOrders();
		
	}
}

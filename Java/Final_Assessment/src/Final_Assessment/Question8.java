package Final_Assessment;

import java.util.ArrayList;
import java.util.List;

// Food menu Class
class FoodMenu {

	// attributes of food menu
	private String name;
	private double price;
	private String catagory;

	// constructor of food menu
	FoodMenu(String name, double price, String catagory) {
		this.name = name;
		this.price = price;
		this.catagory = catagory;
	}

	// gettters
	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	public String getCategory() {
		return catagory;
	}
	
	public String toString() {
		return "Food : " + name + ", Price : " + price + ", Catagory : " + catagory;
	}

}

//class DiscountedFoodItem extends FoodMenu {
//    private double discount;
//
//    public DiscountedFoodItem(String name, double price, String category, double discount) {
//        super(name, price, category);
//        this.discount = discount;
//    }
//    @Override
//    public double getPrice() {
//        return super.getPrice() * (1 - discount);
//    }
//}

// orders class
class Orders {

	private int orderId;
	private List<FoodMenu> foodItems;
	private String status;

	// total number of orders a customer can buy, we will increment the ordercount here
	private static int orderCount = 1;

	// constructor
	public Orders() {
		this.orderId = orderCount++;
		this.foodItems = new ArrayList<>();
		this.status = "pending";
	}
	
	// adding food item to the food menu
	public void addFoodItem(FoodMenu item) {
        foodItems.add(item);
    }
    
	// getter for the food menu to fetch the food items
    public List<FoodMenu> getFoodItems() {
        return foodItems;
    }

    // returning the status of the order
    public String getStatus() {
        return status;
    }
    
    // setter method to set the status of the order
    public void setStatus(String status) {
        this.status = status;
    }
    
    
    public int getOrderId() {
        return orderId;
    }

    // calculating the total amount of the customer
    public double getTotalAmount() {
        double totalAmount = 0;
        for (FoodMenu item : foodItems) {
            totalAmount += item.getPrice();
        }
        return totalAmount;
    }
}

// customer class
class Customer {

	private String name;
	private String contact;
	private String address;
	private List<Orders> orders;

	// constructor
	Customer(String name, String contact, String address) {
		this.name = name;
		this.contact = contact;
		this.address = address;
		this.orders = new ArrayList<>();
	}

	// getters
	public String getName() {
		return name;
	}

	public String getContactNumber() {
		return contact;
	}

	public String getDeliveryAddress() {
		return address;
	}

	public void placeOrder(Orders order) {
		orders.add(order);
	}

	public List<Orders> getOrders() {
		return orders;
	}

}

// main class
public class Question8 {

	public static void main(String[] args) {
		
		// creating list of the food menu
		List<FoodMenu> foodmenu = new ArrayList<>();
		
		// creating the food items
        FoodMenu food1 = new FoodMenu("Marathi Thali", 100, "Main Course");
        FoodMenu food2 = new FoodMenu("Gujrati Thali", 200, "Main Course");
        FoodMenu food3 = new FoodMenu("Coka Cola", 20, "Drinks");
        FoodMenu food4 = new FoodMenu("Ice Cream", 50, "Desserts");
		
        // appending the fooditems to the food menu
        foodmenu.add(food1);
        foodmenu.add(food2);
        foodmenu.add(food3);
        foodmenu.add(food4);

        // Creating customer
        Customer customer = new Customer("Om Parshetti", "9767638526", "Kadugodi Tree park");
		
        System.out.println("---------------Here is Our Food Menu---------------");
        for(FoodMenu foods : foodmenu) {
        	System.out.println(foods);
        }
        
        System.out.println();

        // creating the orders of that customer
        Orders order = new Orders();
        order.addFoodItem(food1);
        order.addFoodItem(food2);
        order.addFoodItem(food3);

        // Place order
        customer.placeOrder(order);
        
        // Updating the order status
        order.setStatus("dispatched");
		
        // printing the output
        System.out.println("Your Order ID: " + order.getOrderId());
        System.out.println("Your Order Status: " + order.getStatus());
        System.out.println("Your Total Amount: " + order.getTotalAmount());

	}

}

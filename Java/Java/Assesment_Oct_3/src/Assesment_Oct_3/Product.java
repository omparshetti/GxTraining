package Assesment_Oct_3;

public class Product {

	private int id;
	private String name;
	private double price;
	private int quantity;

	// cunstructor
	Product(int id, String name, double price, int quantity) {

		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	// setters
	void setProductPrice(double price) {
		this.price = price;
	}
	
	void setProductQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	// getters
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public String toString(){
		return "Product Id : " + id + "\nProduct Name : " + name + "\nPrice : " + price + "\nQuantity : " + quantity;
	}

}

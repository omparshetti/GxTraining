/*
Question : Design an inventory management system for a retail store 
where products are categorized and managed using collections. 
Each product should have a unique ID within its category, and the system must support product addition, removal, and updates. 
Additionally, the system should allow users to search for products by partial name across all categories 
and provide a feature to display all products in a category, sorted by price. 
How will you ensure data integrity, optimize search functionality, and implement sorting?

Scenario:

You are developing an inventory management system that tracks products by their ID, name, price, and quantity 
and organizes them into categories (e.g., electronics, groceries). 
Each category contains a unique set of products, with no duplicate ID allowed within the same category. 
The system should allow users to:

The system must support product addition, removal, and updates.
Search for products using a partial match of their name across all categories.
Display all products within a category, sorted by price from lowest to highest.

Steps to Implement:

Use a Map for Categorization:
Implement a Map where the key represents the product category (e.g., "Electronics", "Groceries") 
and the value is a Set of products, ensuring each product has attributes like ID, name, price, and quantity.
Use a Set to ensure unique product IDs within each category.
Adding, Removing, and Updating Products:
Write methods to add a new product to a category, ensuring no duplicate product IDs exist within the Set.
Implement methods to remove products from a category and update their details such as price or quantity.
Search Products by Partial Name:
Develop a search feature that allows users to search across all categories using a partial match on product names.
Discuss the complexity of this search operation and suggest potential optimizations, such as using a search index or filtering techniques.
Sorting Products by Price:
Implement a feature to sort all products within a category by price, from lowest to highest.
Ensure the sorted list is returned without affecting the underlying Set, as Sets do not maintain order. 
Consider how to handle multiple products with the same price.
*/

package Assesment_Oct_3;

import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Inventory inventory = new Inventory();
		
		Scanner sc = new Scanner(System.in);
		
		int wantToContinue = 1;
		do {
			System.out.println("Welcome To Our Inventory!");
			System.out.println("1.Add Product \n2.Remove Product \n3.Update Product \n4.Search Product \n5.Sort by Price  \n6.Display Products \n7.Exit");
			int choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				
				System.out.println("Enter Catagory : ");
				String catagory = sc.next();
				
				System.out.println("Enter Product Id : ");
				int id = sc.nextInt();
				
				System.out.println("Enter Product name : ");
				String name = sc.next();
				
				System.out.println("Enter Product Price : ");
				double price = sc.nextDouble();
				
				System.out.println("Enter Quantity : ");
				int quantity = sc.nextInt();
				
				inventory.addProduct(catagory, new Product(id, name, price, quantity));
				
				break;

			case 2:
				System.out.println("Enter catagory to Remove : ");
				int removeCatagory = sc.nextInt();
				
				System.out.println("Enter Product Id to Remove : ");
				int removeId = sc.nextInt();
				
				inventory.removeProduct(removeCatagory ,removeId);
				break;
				
			case 3 : 
				System.out.println("Enter catagory to Update : ");
				String updateCatagory = sc.next();
				
				System.out.println("Enter Product id to Update that Product : ");
				int updateId = sc.nextInt();
				
				System.out.println("Enter new Price : ");
				double updatePrice = sc.nextDouble();
				
				System.out.println("Enter New Quantity : ");
				int updateQuantity = sc.nextInt();
				
				inventory.updateProduct(updateCatagory, updateId, updatePrice, updateQuantity);
				
				break;
				
			case 4 :
				System.out.println("Enter Product Name to Search : ");
				String searchByName = sc.next();
				
				List<Product> searchResults = inventory.searchProduct(searchByName);
                System.out.println("Search results: " + searchResults);
				
				
				
				break;
			
			case 5 :
				System.out.println("Enter the catagory to sort by price(Lowest to Gighest) : ");
				String sortByPrice = sc.next();
				
				List<Product> sortedProducts = inventory.sortProduct(sortByPrice);
                System.out.println("Products sorted by price : " + sortedProducts);

				
		
				break;
			
			case 6 :
				inventory.displayProducts();
				break;
				
			case 7 :
				
				return;
				
			default:
				
				System.out.println("Enter the valid input!");
				break;
			}
			
			System.out.println("Do you want to continue? 1.Yes 2.No");
			wantToContinue = sc.nextInt();
		} while(wantToContinue!=2);
		
		System.out.println("Outside");
	}
	


	

}

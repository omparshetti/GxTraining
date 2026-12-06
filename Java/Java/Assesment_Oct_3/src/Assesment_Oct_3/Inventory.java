package Assesment_Oct_3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Inventory {
	
	private Map<String, Set<Product>> catagories;
	
	public Inventory() {
		// TODO Auto-generated constructor stub
		catagories = new HashMap<>();
	}
	
	public void addProduct(String catagory, Product product) {
		// TODO Auto-generated method stub
		
		catagories.putIfAbsent(catagory, new HashSet<Product>());
		
		Set<Product> products = catagories.get(catagory);
		if (products.add(product)) {
			System.out.println("Product added successfully!");
		} else {
			System.out.println("Product already exists");
		}
		
//		System.out.println(products);
		
	}

	public void removeProduct(int removeCatagory, int removeId) {
		
		Set<Product> products = catagories.get(removeCatagory);
		if (products != null) {
			products.removeIf(product -> product.getId() == removeId);
            System.out.println("Product removed successfully.");

		} else {
			System.out.println("Product not found.");
		}
	}
	
	public void updateProduct(String updateCatagory ,int updateId, double updatePrice, int updateQuantity) {
		// TODO Auto-generated method stub
		
		Set<Product> products = catagories.get(updateCatagory);
		if (products != null) {
		for (Product product : products) {
			if (product.getId() == updateId) {
				product.setProductPrice(updatePrice);
				product.setProductQuantity(updateQuantity);
				System.out.println("Product updated successfully.");
                return;
			}
		}
		} else {
			System.out.println("Product Not Found!");
		}
		
	}

	public List<Product> searchProduct(String searchByName) {

		return null;
		
	}

	public List<Product> sortProduct(String catagory) {
		Set<Product> products = catagories.get(catagory);
        if (products != null) {
            List<Product> sortedProducts = new ArrayList<>(products);
            sortedProducts.sort(Comparator.comparingDouble(Product::getPrice));
            return sortedProducts;
        }
        return Collections.emptyList();

		
	}

	public void displayProducts() {
		// TODO Auto-generated method stub
		
		System.out.println(catagories.toString());
		
	}
}















//
//List<Product> result = new ArrayList<>();
//for (Set<Product> products : catagories.values()) {
//    for (Product product : products) {
//        if (product.getName().toLowerCase().contains(searchByName.toLowerCase())) {
//            result.add(product);
//        }
//    }
//}
//return result;

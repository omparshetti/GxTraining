
//	You have a list of Product objects with the following properties:
//		productId (String)
//		category (String)
//		price (BigDecimal)
//		rating (Double)
//	Write a method filterAndSortProducts(List<Product> products, String category, BigDecimal minPrice, Double minRating)
//	that returns a list of products filtered by the given category, minimum price, and minimum rating.
//	The filtered list should be sorted by price in ascending order.


package Sep_17;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

// Item Class
class Item {

    private String productId;
    private String catagory;
    private BigDecimal price;
    private Double rating;

    public Item(String productId, String catagory, BigDecimal price, Double rating) {

        this.productId = productId;
        this.catagory = catagory;
        this.price = price;
        this.rating = rating;
    }

    // Getters
    public String getId() { 
    	return productId; 
    }
    
    public String getType() { 
    	return catagory; 
    }
    
    public BigDecimal getCost() { 
    	return price; 
    }
    
    public Double getReviewScore() { 
    	return rating; 
    }
    
    public String toString(){
    	return productId + " " + catagory + " " + price + " " + rating; 
    }
}

public class Problem_Statement_2 {

    public static List<Item> filterAndSortItems(List<Item> items, String catagory, BigDecimal minCost, Double minReviewScore) {

        return items.stream()
                    .filter(i -> i.getType().equals(catagory) &&
                                 i.getCost().compareTo(minCost) >= 0 &&
                                 i.getReviewScore() >= minReviewScore)
                    .sorted(Comparator.comparing(Item::getCost))
                    .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        // Sample products
        List<Item> items = Arrays.asList(

            new Item("Product1", "Electronics", new BigDecimal("150.00"), 4.5),
            new Item("Product2", "Electronics", new BigDecimal("200.00"), 4.0),
            new Item("Product3", "Books", new BigDecimal("20.00"), 4.8),
            new Item("Product4", "Books", new BigDecimal("15.00"), 3.5),
            new Item("Product5", "Clothing", new BigDecimal("50.00"), 4.2)
        );

        // Filter and sort items
//        List<Item> filteredSortedItems = filterAndSortItems(items, "Books", new BigDecimal("10.00"), 4.0); // [Product3 Books 20.00 4.8]
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Catagory to sort : ");
        String catagory = sc.nextLine();
        
        System.out.println("Enter Minimun Amount : ");
        BigDecimal bc = sc.nextBigDecimal();
        
        System.out.println("Enter Minimum Rating : ");
        Double rate = sc.nextDouble();
        
        
        List<Item> filteredSortedItems = filterAndSortItems(items, catagory,bc,rate); // [Product3 Books 20.00 4.8]
        System.out.println("Filtered and Sorted Items: " + filteredSortedItems);
    }
} 
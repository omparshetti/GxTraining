package October_22;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Painting {
	String type;
	int price;
	
	Painting(String type, int price){
		this.type = type;
		this.price = price;
	}

	@Override
	public String toString() {
		return "Painting [type=" + type + ", price=" + price + "]";
	}
	
	
}

public class PreDefined {

	public static void main(String[] args) {
		
		List<Painting> paintings = new ArrayList<Painting>();
		
		paintings.add(new Painting("Portrait", 5000));
		paintings.add(new Painting("Landscape", 3000));
		paintings.add(new Painting("Canvas", 2000));
		
		Predicate<Painting> isExpensive = e -> e.price > 2500;
		
		
		Consumer<Painting> consumer = e -> System.out.println("Painting is of type : " + e.type);
		paintings.forEach(consumer);
		
		Function<Painting, String> function = e -> e.type;
		System.out.println(function);
		
		Supplier<Painting> addPainting = () -> new Painting("Sketch", 1300);
		System.out.println(addPainting);
		
		paintings.stream().filter(isExpensive).map(function).forEach(System.out::println);
	}

}

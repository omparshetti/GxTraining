
//	You are designing a library management system in Java. The system has different types of media items such as 
//		books, magazines, and DVDs. Each media type has its own unique attributes and behaviors.
//	1.	Design an abstract class MediaItem that defines common properties and methods for all media items. 
//		This abstract class should include:
//		Common attributes such as title, author, and publicationDate.
//		Abstract methods that must be implemented by subclasses, such as getDetails() and calculateLateFee().
//	2.	Create an interface Borrowable that represents items that can be borrowed. This interface should define:
//		Methods for borrowing and returning items, such as borrow() and returnItem().
//	3.	Implement two concrete classes:
//		Book that extends MediaItem and implements Borrowable. The Book class should have specific attributes like isbn and methods like 
//		getDetails() and calculateLateFee() tailored for books.
//		Magazine that extends MediaItem and implements Borrowable. The Magazine class should include specific attributes like 
//		issueNumber and override methods like getDetails() and calculateLateFee().
//	4.	In your implementation, ensure that both Book and Magazine correctly utilize the abstract methods from MediaItem and 
//		the methods from Borrowable. Demonstrate polymorphism by creating a list of Borrowable items and perform operations 
//		such as borrowing and returning.



package Sep_13;
import java.util.ArrayList;
import java.util.List;

// Car class
class Car {
    private String carId;
    private String model;
    private String make;
    private String licensePlate;
    private boolean isAvailable;

    public Car(String carId, String model, String make, String licensePlate) {
        this.carId = carId;
        this.model = model;
        this.make = make;
        this.licensePlate = licensePlate;
        this.isAvailable = true;
    }

    public String getCarId() {
        return carId;
    }

    public String getModel() {
        return model;
    }

    public String getMake() {
        return make;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

// Customer class
class Customer {
    private String customerId;
    private String name;
    private List<Car> rentedCars;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.rentedCars = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public List<Car> getRentedCars() {
        return rentedCars;
    }

    public boolean rentCar(Car car) {
        if (rentedCars.size() >= 2) {
            System.out.println("Cannot rent more than 2 cars at a time.");
            return false;
        }
        if (!car.isAvailable()) {
            System.out.println("Car is already rented.");
            return false;
        }
        rentedCars.add(car);
        car.setAvailable(false);
        return true;
    }

    public void returnCar(Car car) {
        if (rentedCars.remove(car)) {
            car.setAvailable(true);
        }
    }
}

// RentalAgency class
class RentalAgency {
    private List<Car> cars;

    public RentalAgency() {
        this.cars = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public Car findCarById(String carId) {
        for (Car car : cars) {
            if (car.getCarId().equals(carId)) {
                return car;
            }
        }
        return null;
    }

    public void rentCarToCustomer(String carId, Customer customer) {
        Car car = findCarById(carId);
        if (car != null) {
            customer.rentCar(car);
        } else {
            System.out.println("Car not found.");
        }
    }

    public void returnCarFromCustomer(String carId, Customer customer) {
        Car car = findCarById(carId);
        if (car != null) {
            customer.returnCar(car);
        } else {
            System.out.println("Car not found.");
        }
    }

    public void displayAvailableCars() {
        for (Car car : cars) {
            if (car.isAvailable()) {
                System.out.println("Car ID: " + car.getCarId() + ", Model: " + car.getModel() + ", Make: " + car.getMake() + ", License Plate: " + car.getLicensePlate());
            }
        }
    }
}

// Main class to demonstrate the system
public class Question_2 {
    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency();

        Car car1 = new Car("1", "Model S", "Tesla", "ABC123");
        Car car2 = new Car("2", "Model 3", "Tesla", "DEF456");
        Car car3 = new Car("3", "Mustang", "Ford", "GHI789");

        agency.addCar(car1);
        agency.addCar(car2);
        agency.addCar(car3);

        Customer customer1 = new Customer("C1", "John Doe");

        agency.rentCarToCustomer("1", customer1);
        agency.rentCarToCustomer("2", customer1);
        agency.rentCarToCustomer("3", customer1); // Should print a message indicating the limit has been reached

        agency.displayAvailableCars(); // Should display only car3

        customer1.returnCar(car1);
        agency.displayAvailableCars(); // Should display car1 and car3
    }
}

package javafeatures;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaFeatures {
    public static void main(String[] args) {
    	
        lambdaExpressions(); // Java 8
        functionalInterfaces(); // Java 8
        streamAPI(); // Java 8
        defaultStaticMethods(); // Java 8
        optional(); // Java 8
        dateTimeAPI(); // Java 8
        collectors(); // Java 8
        privateMethodsInInterface(); // Java 9
        immutableCollections(); // Java 9
        httpClient(); // Java 9
        processAPIEnhancements(); // Java 9
        localVariableTypeInference(); // Java 10
        newStringMethods(); // Java 11
        newFileMethods(); // Java 11
        optionalAPIEnhancements(); // Java 11
        enhancedDiamondOperator(); // Java 11
        improvedCompletableFuture(); // Java 11
        staticWalkingAPI(); // Java 11
        compactStringStorage(); // Java 11
        switchExpressions(); // Java 12
        textBlocks(); // Java 13
        records(); // Java 14
        hiddenClasses(); // Java 14
        sealedClasses(); // Java 15
        vectorAPI(); // Java 16
        sealedClasses(); // Java 17
        virtualThreads(); // Java 19
        parallelStream(); // Java 21
        streamAPIEnhancements(); // Java 21
        compactNumberFormatting(); // Java 21
        codeSnippets(); // Java 21

    }

    // 1. Lambda Expressions (Java 8)
    private static void lambdaExpressions() {
        System.out.println("\n----- Lambda Expressions (Java 8) -----");
        
        // Pre-Java 8 way
        Runnable oldWay = new Runnable() {
            @Override
            public void run() {
                System.out.println("Old way: Anonymous inner class");
            }
        };
        
        // Java 8 Lambda way
        Runnable lambdaWay = () -> System.out.println("New way: Lambda expression");
        
        oldWay.run();
        lambdaWay.run();
    }
    
    // 2. Functional Interfaces (Java 8) 
    // Custom functional interface
    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }
    
    private static void functionalInterfaces() {
        System.out.println("\n----- Functional Interfaces (Java 8) -----");
        
        // Using built-in functional interface
        Predicate<String> isEmpty = str -> str.isEmpty();
        System.out.println("Is empty: " + isEmpty.test(""));
        System.out.println("Is empty: " + isEmpty.test("Hello"));
        
        // Using custom functional interface
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        
        System.out.println("5 + 3 = " + add.calculate(5, 3));
        System.out.println("5 - 3 = " + subtract.calculate(5, 3));
    }
    
    // 3. Stream API (Java 8)
    private static void streamAPI() {
        System.out.println("\n----- Stream API (Java 8) -----");
        
        List<String> names = List.of("Om", "Rohit", "Shahid", "Aditya", "Tejas");
        
        // Filter, map, sort and collect operations
        List<String> filteredNames = names.stream()
            .filter(name -> name.length() > 3)
            .map(String::toUpperCase)
            .sorted()
            .collect(Collectors.toList());
        
        System.out.println("Original names: " + names);
        System.out.println("Filtered, mapped, and sorted names: " + filteredNames);
        
        // Reduce operation
        int totalLetters = names.stream()
            .mapToInt(String::length)
            .sum();
        
        System.out.println("Total letters in all names: " + totalLetters);
    }
    
    // 4. Default & Static Methods in Interfaces (Java 8)
    
    // Interface with default and static methods
    interface Vehicle {
        void getBrand();
        
        // Default method
        default void print() {
            System.out.println("Vehicle brand: ");
            getBrand();
        }
        
        // Static method
        static String getSpeedInfo() {
            return "All vehicles have a speed.";
        }
    }
    
    // Implementation of the interface
    static class Car implements Vehicle {
        private String brand;
        
        Car(String brand) {
            this.brand = brand;
        }
        
        @Override
        public void getBrand() {
            System.out.println(this.brand);
        }
    }
    
    //main method
    private static void defaultStaticMethods() {
        System.out.println("\n----- Default & Static Methods in Interfaces (Java 8) -----");
        
        // Using the interface with default and static methods
        Vehicle car = new Car("Toyota");
        car.print();
        
        // Using static method
        System.out.println("Speed Info: " + Vehicle.getSpeedInfo());
    }
    
    // 5. Optional (Java 8)
    private static void optional() {
        System.out.println("\n----- Optional (Java 8) -----");
        
        // Using Optional to avoid NullPointerException
        Optional<String> emptyOptional = Optional.empty();
        Optional<String> nameOptional = Optional.of("Om");
        
        // Get value if present, otherwise use default value
        String name1 = emptyOptional.orElse("Unknown");
        String name2 = nameOptional.orElse("Unknown");
        
        System.out.println("Empty optional with default: " + name1);
        System.out.println("Filled optional: " + name2);
        
        // Handle with ifPresent
        emptyOptional.ifPresent(name -> System.out.println("This won't print"));
        nameOptional.ifPresent(name -> System.out.println("Name is present: " + name));
        
        // Filter and map
        nameOptional
            .filter(name -> name.length() < 3)
            .ifPresent(name -> System.out.println("Name l than 3 chars: " + name));
    }
    
    // 6. New Date & Time API (Java 8)
    private static void dateTimeAPI() {
        System.out.println("\n----- New Date & Time API (Java 8) -----");
        
        // Local date and time
        LocalDate today = LocalDate.now();
        LocalTime now =LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        
        System.out.println("Today: " + today);
        System.out.println("Now: " + now);
        System.out.println("Date and time: " + dateTime);
        
        // Date manipulation
        LocalDate tomorrow = today.plusDays(1);
        LocalDate nextMonth = today.plusMonths(1);
        
        System.out.println("Tomorrow: " + tomorrow);
        System.out.println("Next month: " + nextMonth);
        
        // Time zones
        ZonedDateTime bangloreTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("Banglore time: " + bangloreTime);
        
        // Period and Duration
        Period period = Period.between(today, nextMonth);
        System.out.println("Period between today and next month: " + period);
    }
    
    // 7. Collectors (Java 8)
    
    // Product class for collectors demo
    static class Product {
        private String name;
        private String category;
        private double price;
        
        Product(String name, String category, double price) {
            this.name = name;
            this.category = category;
            this.price = price;
        }
        
        String getName() { return name; }
        String getCategory() { return category; }
        double getPrice() { return price; }
    }
    
    private static void collectors() {
        System.out.println("\n----- Collectors (Java 8) -----");
        
        List<Product> products = List.of(
            new Product("Laptop", "Electronics", 60000.00),
            new Product("Phone", "Electronics", 22000.00),
            new Product("Desk", "Furniture", 3500.00),
            new Product("Chair", "Furniture", 800.00),
            new Product("Tablet", "Electronics", 7000.00)
        );
        
        // Group by category
        Map<String, List<Product>> groupByCategory = products.stream()
            .collect(Collectors.groupingBy(Product::getCategory));
        
        System.out.println("Products grouped by category:");
        groupByCategory.forEach((category, prods) -> {
            System.out.println(category + ": " + prods.stream()
                .map(Product::getName)
                .collect(Collectors.joining(", ")));
        });
        
        // Average price by category
        Map<String, Double> avgPriceByCategory = products.stream()
            .collect(Collectors.groupingBy(
                Product::getCategory,
                Collectors.averagingDouble(Product::getPrice)
            ));
        
        System.out.println("\nAverage price by category:");
        avgPriceByCategory.forEach((category, avgPrice) -> 
            System.out.println(category + ": ₹" + avgPrice));
        
        // Partitioning
        Map<Boolean, List<Product>> expensiveProducts = products.stream()
            .collect(Collectors.partitioningBy(p -> p.getPrice() > 20000));
        
        System.out.println("\nExpensive products (>₹20000):");
        expensiveProducts.get(true).forEach(p -> 
            System.out.println(p.getName() + " - ₹" + p.getPrice()));
    }
    
    // 8. Private Methods in Interfaces (Java 9)
    // Interface with private methods
    interface Logger {
        void log(String message);
        
        // Default methods that use private helper methods
        default void logInfo(String message) {
            log(addLogLevel("INFO", message));
        }
        
        default void logWarning(String message) {
            log(addLogLevel("WARNING", message));
        }
        
        default void logError(String message) {
            log(addLogLevel("ERROR", message));
        }
        
        // Private helper method (Java 9 feature)
        private String addLogLevel(String level, String message) {
            return String.format("[%s] %s - %s", level, getCurrentTimestamp(), message);
        }
        
        // Private static helper method (Java 9 feature)
        private static String getCurrentTimestamp() {
            return LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        }
    }
    
    // Implementation of Logger
    static class ConsoleLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println(message);
        }
    }
    
    //main method
    private static void privateMethodsInInterface() {
        System.out.println("\n----- Private Methods in Interfaces (Java 9) -----");
        
        Logger consoleLogger = new ConsoleLogger();
        consoleLogger.logInfo("This is an info message");
        consoleLogger.logWarning("This is a warning message");
        consoleLogger.logError("This is an error message");
    }
    
    // 9. Factory Methods for Immutable Collections (Java 9)
    private static void immutableCollections() {
        System.out.println("\n----- Factory Methods for Immutable Collections (Java 9) -----");
        
        // Old way to create immutable collections
        List<String> oldWayList = Collections.unmodifiableList(
            new ArrayList<>(Arrays.asList("one", "two", "three"))
        );
        
        // New way using factory methods
        List<String> list = List.of("one", "two", "three");
        Set<String> set = Set.of("one", "two", "three");
        Map<String, Integer> map = Map.of(
            "one", 1,
            "two", 2,
            "three", 3
        );
        
        System.out.println("Immutable List: " + list);
        System.out.println("Immutable Set: " + set);
        System.out.println("Immutable Map: " + map);
        
        // This will throw UnsupportedOperationException
        try {
            list.add("four");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify an immutable list!");
        }
    }
    
    // 10. HTTP/2 Client (Java 11)
    private static void httpClient() {
        System.out.println("\n----- HTTP/2 Client (Java 11) -----");
        
        // Build HTTP client
        HttpClient client = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .connectTimeout(Duration.ofSeconds(10))
            .build();
        
        // Create a request
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/get"))
            .timeout(Duration.ofSeconds(10))
            .header("Accept", "application/json")
            .GET()
            .build();
        
        System.out.println("Sending HTTP request to: " + request.uri());
        
        // Sending the request asynchronously - in real code would handle this with proper exception handling
        try {
            client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(body -> System.out.println("Response body (first 100 chars): " + 
                    (body.length() > 100 ? body.substring(0, 100) + "..." : body)))
                .join();
        } catch (Exception e) {
            System.out.println("HTTP request failed: " + e.getMessage());
        }
    }
    
    // 11. Try-With-Resources Improvement (Java 9)
    // Auto-closeable resource for try-with-resources demo
    static class MyResource implements AutoCloseable {
        private String name;
        
        MyResource(String name) {
            this.name = name;
            System.out.println("Resource created: " + name);
        }
        
        String getName() {
            return name;
        }
        
        @Override
        public void close() {
            System.out.println("Resource closed: " + name);
        }
    }
    
    //main class
    private static void tryWithResources() {
        System.out.println("\n----- Try-With-Resources Improvement (Java 9) -----");
        
        // Create a resource
        MyResource resource = new MyResource("demo");
        
        // Java 9+ way - resource can be declared outside try block
        try (resource) {
            System.out.println("Using resource: " + resource.getName());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // 12. New String Methods (Java 11)
    private static void newStringMethods() {
        System.out.println("\n----- New String Methods (Java 11) -----");
        
        // isBlank()
        String emptyString = "    ";
        System.out.println("Is blank: " + emptyString.isBlank());  // true
        
        // lines()
        String multiline = "Line 1\nLine 2\nLine 3";
        multiline.lines().forEach(line -> System.out.println("Line: " + line));
        
        // strip(), stripLeading(), stripTrailing()
        String textWithSpaces = "  Hello World!  ";
        System.out.println("Original: '" + textWithSpaces + "'");
        System.out.println("Stripped: '" + textWithSpaces.strip() + "'");
        System.out.println("Strip leading: '" + textWithSpaces.stripLeading() + "'");
        System.out.println("Strip trailing: '" + textWithSpaces.stripTrailing() + "'");
        
        // repeat()
        String star = "*";
        System.out.println("Repeated: " + star.repeat(10));
    }
    
    // 13. New File Methods (Java 11)
    private static void newFileMethods() {
        System.out.println("\n----- New File Methods (Java 11) -----");
        
        // Path for our file operations
        Path tempFile;
        
        try {
            // Create a temporary file
            tempFile = Files.createTempFile("demo", ".txt");
            System.out.println("Created temp file: " + tempFile);
            
            // writeString method
            Files.writeString(tempFile, "Hello, Java 11 Files API!");
            System.out.println("Content written to file.");
            
            // readString method
            String content = Files.readString(tempFile);
            System.out.println("Read from file: " + content);
            
            // Create another temp file to compare
            Path anotherFile = Files.createTempFile("demo", ".txt");
            Files.writeString(anotherFile, "Different content");
            
            // isSameFile method
            boolean sameFile = Files.isSameFile(tempFile, tempFile);
            boolean differentFile = Files.isSameFile(tempFile, anotherFile);
            
            System.out.println("Is same file with itself? " + sameFile);
            System.out.println("Is same file with another file? " + differentFile);
            
            // Clean up
            Files.delete(tempFile);
            Files.delete(anotherFile);
            System.out.println("Temp files deleted.");
            
        } catch (Exception e) {
            System.out.println("File operation error: " + e.getMessage());
        }
    }
    
    // 14. Switch Expressions (Java 14)
    private static void switchExpressions() {
        System.out.println("\n----- Switch Expressions (Java 14) -----");
        
        for (var day : DayOfWeek.values()) {
            // Traditional switch statement (before Java 14)
            String typeOfDayOld;
            switch (day) {
                case MONDAY:
                	typeOfDayOld = "Weekday";
                    break;
                case TUESDAY:
                	typeOfDayOld = "Weekday";
                    break;
                case WEDNESDAY:
                	typeOfDayOld = "Weekday";
                    break;
                case THURSDAY:
                	typeOfDayOld = "Weekday";
                    break;
                case FRIDAY:
                    typeOfDayOld = "Weekday";
                    break;
                case SATURDAY:
                	typeOfDayOld = "Weekend";
                    break;
                case SUNDAY:
                    typeOfDayOld = "Weekend";
                    break;
                default:
                    typeOfDayOld = "Unknown";
            }
            
            // New switch expression (Java 14)
            String typeOfDayNew = switch (day) {
                case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> "Weekday";
                case SATURDAY, SUNDAY -> "Weekend";
            };
            
            System.out.println(day + " is a " + typeOfDayNew);
        }
        
        // Switch expression with yield
        var fruit = "Apple";
        String fruitDescription = switch (fruit) {
            case "Apple" -> {
                System.out.println("Processing apple...");
                yield "A red fruit";
            }
            case "Orange" -> {
                System.out.println("Processing orange...");
                yield "A citrus fruit";
            }
            default -> "Unknown fruit";
        };
        
        System.out.println(fruit + " description: " + fruitDescription);
    }
    
    // 15. Compact Number Formatting (Java 12)
    private static void compactNumberFormatting() {
        System.out.println("\n----- Compact Number Formatting (Java 12) -----");
        
        NumberFormat shortFormat = NumberFormat.getCompactNumberInstance(
            Locale.US, NumberFormat.Style.SHORT);
            
        NumberFormat longFormat = NumberFormat.getCompactNumberInstance(
            Locale.US, NumberFormat.Style.LONG);
        
        // Format different numbers
        long[] numbers = {1000, 10000, 100000, 1000000, 1000000000};
        
        for (long number : numbers) {
            System.out.println(number + " in short form: " + shortFormat.format(number));
            System.out.println(number + " in long form: " + longFormat.format(number));
        }
        
        // Try with different locales
        NumberFormat germanFormat = NumberFormat.getCompactNumberInstance(
            Locale.GERMANY, NumberFormat.Style.SHORT);
            
        System.out.println("\nIn German locale:");
        for (long number : numbers) {
            System.out.println(number + " in short form: " + germanFormat.format(number));
        }
    }
    
    // 16. Text Blocks (Java 15)
    private static void textBlocks() {
        System.out.println("\n----- Text Blocks (Java 15) -----");
        
        // Old way of multiline string
        String oldWay = "{\n" +
                       "  \"name\": \"Om Parshetti\",\n" +
                       "  \"age\": 22,\n" +
                       "  \"address\": {\n" +
                       "    \"city\": \"Solapur\"\n" +
                       "    \"pincode\": 413002,\n" +
                       "  }\n" +
                       "}";
        
        // New way using text blocks
        String jsonString = """
            {
              "name": "Om Parshetti",
              "age": 22,
              "address": {
                "city": "Solapur"
                "Pincode": 413002,
              }
            }
            """;
        
        System.out.println("JSON using text blocks:\n" + jsonString);
        
        // HTML example
        String html = """
            <!DOCTYPE html>
            <html>
                <head>
                    <title>Text Blocks </title>
                </head>
                <body>
                    <h1>Java Text Blocks</h1>
                    <p>Hi Endava Solutions...</p>
                </body>
            </html>
            """;
            
        System.out.println("\nHTML using text blocks (first 50 chars):\n" + html.substring(0, 50) + "...");
    }
    
    // 17. Records (Java 16)
    // Record declarations (Java 16)
    record Person(String name, int age) {
        // Compact constructor for validation
        public Person {
            if (name == null) {
                throw new IllegalArgumentException("Name cannot be null");
            }
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative");
            }
        }
    }
    
    record Address(String city, String zipCode) {}
    
    record Employee(String name, int age, String department, double salary) {}
    
    private static void records() {
        System.out.println("\n----- Records (Java 16) -----");
        
        // Create records
        Person person = new Person("Om Parshetti", 30);
        Address address = new Address("Solapur", "423002");
        Employee employee = new Employee("Sunita Williams", 40, "Space Technology", 8500000.0);
        
        // Use automatically generated methods
        System.out.println("Person: " + person);
        System.out.println("Person name: " + person.name());
        System.out.println("Person age: " + person.age());
        
        System.out.println("\nAddress: " + address);
        System.out.println("\nEmployee: " + employee);
        
        // Using the compact constructor
        try {
            Person invalidPerson = new Person(null, 25);
        } catch (IllegalArgumentException e) {
            System.out.println("\nValidation error: " + e.getMessage());
        }
    }
    
    // 18. Sealed Classes (Java 17)
    // Pattern matching with sealed classes
    private static String getShapeDescription(Shape shape) {
        return switch (shape) {
            case Circle c -> "Circle with radius " + c.radius();
            case Rectangle r -> "Rectangle with width " + r.width() + " and height " + r.height();
            case Square s -> "Square with side " + s.side();
            // No default needed as all permitted types are covered
        };
    }
    
    // Sealed class hierarchy (Java 17)
    sealed static abstract class Shape permits Circle, Rectangle, Square {
        abstract double calculateArea();
    }
    
    static final class Circle extends Shape {
        private final double radius;
        
        Circle(double radius) {
            this.radius = radius;
        }
        
        double radius() { return radius; }
        
        @Override
        double calculateArea() {
            return Math.PI * radius * radius;
        }
    }
    
    static final class Rectangle extends Shape {
        private final double width;
        private final double height;
        
        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        
        double width() { return width; }
        double height() { return height; }
        
        @Override
        double calculateArea() {
            return width * height;
        }
    }
    
    static final class Square extends Shape {
        private final double side;
        
        Square(double side) {
            this.side = side;
        }
        
        double side() { return side; }
        
        @Override
        double calculateArea() {
            return side * side;
        }
    }
    
    private static void sealedClasses() {
        System.out.println("\n----- Sealed Classes (Java 17) -----");
        
        // Create instances of permitted subclasses
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape square = new Square(3.0);
        
        // Use the shapes
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        System.out.println("Square area: " + square.calculateArea());
        
        // Pattern matching with sealed types
        String description = getShapeDescription(circle);
        System.out.println("Shape description: " + description);
    }
    
    // 19. Virtual Threads (Java 21)
    private static void virtualThreads() {
        System.out.println("\n----- Virtual Threads (Java 21) -----");
        
        try {
            // Create and start a virtual thread using the builder
            Thread vThread = Thread.ofVirtual().name("virtual-demo").start(() -> {
                System.out.println("Hello from virtual thread: " + Thread.currentThread());
                try {
                    Thread.sleep(100); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Virtual thread completing work");
            });
            
            // Create a platform thread for comparison
            Thread pThread = new Thread(() -> {
                System.out.println("Hello from platform thread: " + Thread.currentThread());
            });
            pThread.start();
            
            // Await completion of threads
            vThread.join();
            pThread.join();
            
            // Virtual threads with ExecutorService
            System.out.println("\nRunning multiple virtual threads with ExecutorService:");
            
            try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                for (int i = 0; i < 5; i++) {
                    final int taskId = i;
                    executor.submit(() -> {
                        System.out.println("Task " + taskId + " running in thread: " + Thread.currentThread());
                        try {
                            Thread.sleep(50); 
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        return "Result from task " + taskId;
                    });
                }
            }
            
            System.out.println("All virtual threads completed");
            
        } catch (Exception e) {
            System.out.println("Error in virtual threads demo: " + e.getMessage());
        }
    }
    
    // 20. Parallel Stream (Java 8)
    // Helper method for parallel stream
    private static long complexComputation(int n) {
        try {
            Thread.sleep(1); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return n * n;
    }
    
    private static void parallelStream() {
        System.out.println("\n----- Parallel Stream (Java 8) -----");
        
        // Generate a large list of numbers
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
            numbers.add(i);
        }
        
        // Sequential processing
        long startSeq = System.currentTimeMillis();
        long sumSeq = numbers.stream()
                            .filter(n -> n % 2 == 0)
                            .mapToLong(JavaFeatures::complexComputation)
                            .sum();
        long endSeq = System.currentTimeMillis();
        
        // Parallel processing
        long startPar = System.currentTimeMillis();
        long sumPar = numbers.parallelStream()
                            .filter(n -> n % 2 == 0)
                            .mapToLong(JavaFeatures::complexComputation)
                            .sum();
        long endPar = System.currentTimeMillis();
        
        System.out.println("Sequential sum: " + sumSeq + " took " + (endSeq - startSeq) + "ms");
        System.out.println("Parallel sum: " + sumPar + " took " + (endPar - startPar) + "ms");
        
        // Another parallel stream example with reduction
        List<String> words = List.of(
            "apple", "banana", "orange", "pear", "grape", "kiwi", "strawberry", "blueberry"
        );
        
        int totalLength = words.parallelStream()
                              .map(String::length)
                              .reduce(0, Integer::sum);
        
        System.out.println("Total length of all words: " + totalLength);
    }
    
    // 21. Process API Enhancements (Java 9)
    private static void processAPIEnhancements() {
        System.out.println("\n----- Process API Enhancements (Java 9) -----");
        
        // Get current process information
        ProcessHandle currentProcess = ProcessHandle.current();
        ProcessHandle.Info processInfo = currentProcess.info();
        
        System.out.println("Current Process:");
        System.out.println("  PID: " + currentProcess.pid());
        System.out.println("  Is alive: " + currentProcess.isAlive());
        processInfo.command().ifPresent(cmd -> System.out.println("  Command: " + cmd));
        processInfo.commandLine().ifPresent(cmdLine -> System.out.println("  Command line: " + cmdLine));
        processInfo.startInstant().ifPresent(start -> System.out.println("  Start time: " + start));
        processInfo.totalCpuDuration().ifPresent(cpu -> System.out.println("  CPU time: " + cpu));
        processInfo.user().ifPresent(user -> System.out.println("  User: " + user));
        
        // List child processes (if any)
        System.out.println("\nDirect children of current process:");
        currentProcess.children().forEach(child -> 
            System.out.println("  Child PID: " + child.pid()));
        
        // List all descendent processes
        System.out.println("\nAll descendants of current process:");
        currentProcess.descendants().forEach(desc -> 
            System.out.println("  Descendant PID: " + desc.pid()));
        
        // List all processes
        System.out.println("\nSnapshot of all processes (first 5):");
        ProcessHandle.allProcesses()
            .limit(5)
            .forEach(p -> System.out.println("  PID: " + p.pid() + 
                ", Command: " + p.info().command().orElse("Unknown")));
    }
    
    // 22. Stream API Enhancements (Java 9)
    private static void streamAPIEnhancements() {
        System.out.println("\n----- Stream API Enhancements (Java 9) -----");
        
        // 1. takeWhile operation
        List<Integer> numbers = List.of(2, 4, 6, 8, 9, 10, 12);
        
        System.out.println("Original numbers: " + numbers);
        
        List<Integer> taken = numbers.stream()
            .takeWhile(n -> n % 2 == 0)
            .collect(Collectors.toList());
        
        System.out.println("takeWhile even: " + taken);
        
        // 2. dropWhile operation
        List<Integer> dropped = numbers.stream()
            .dropWhile(n -> n % 2 == 0)
            .collect(Collectors.toList());
        
        System.out.println("dropWhile even: " + dropped);
        
        // 3. Stream.iterate with predicate
        System.out.println("\nStream.iterate with predicate:");
        Stream.iterate(1, n -> n <= 10, n -> n + 1)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // 4. Stream.ofNullable
        String nullableValue = null;
        long count = Stream.ofNullable(nullableValue).count();
        System.out.println("\nStream.ofNullable with null value: count = " + count);
        
        String nonNullValue = "Hello";
        Stream.ofNullable(nonNullValue)
            .forEach(s -> System.out.println("Stream.ofNullable with non-null value: " + s));
    }
    
    // 23. Optional API Enhancements (Java 9)
    private static void optionalAPIEnhancements() {
        System.out.println("\n----- Optional API Enhancements (Java 9) -----");
        
        // Optional with a value
        Optional<String> optWithValue = Optional.of("Hello");
        
        // Optional without a value
        Optional<String> emptyOpt = Optional.empty();
        
        // 1. or() method
        Optional<String> result1 = emptyOpt.or(() -> optWithValue);
        System.out.println("emptyOpt.or(() -> optWithValue) = " + result1.orElse("Not found"));
        
        // 2. ifPresentOrElse() method
        System.out.print("optWithValue.ifPresentOrElse(): ");
        optWithValue.ifPresentOrElse(
            value -> System.out.println("Value is present: " + value),
            () -> System.out.println("Value is not present")
        );
        
        System.out.print("emptyOpt.ifPresentOrElse(): ");
        emptyOpt.ifPresentOrElse(
            value -> System.out.println("Value is present: " + value),
            () -> System.out.println("Value is not present")
        );
        
        // 3. stream() method
        System.out.println("\nUsing stream() method on Optional:");
        List<String> valuesList = List.of(
            "First", "Second", "Third" // , null
        );
        
        List<String> nonNullValues = valuesList.stream()
            .map(Optional::ofNullable)
            .flatMap(Optional::stream)
            .collect(Collectors.toList());
        
        System.out.println("Original list (with nulls): " + valuesList);
        System.out.println("Non-null values: " + nonNullValues);
        
        // 4. isEmpty() method (Java 11)
        System.out.println("\nUsing isEmpty() (Java 11):");
        System.out.println("optWithValue.isEmpty() = " + optWithValue.isEmpty());
        System.out.println("emptyOpt.isEmpty() = " + emptyOpt.isEmpty());
    }
    
    // 24. Enhanced Diamond Operator (<>) for Anonymous Inner Classes (Java 9)
    // Generic class for diamond operator demo
    static class GenericBox<T> {
        private T value;
        
        GenericBox(T value) {
            this.value = value;
        }
        
        T getValue() {
            return value;
        }
        
        void printInfo() {
            System.out.println("Box value: " + value);
        }
    }
    
    private static void enhancedDiamondOperator() {
        System.out.println("\n----- Enhanced Diamond Operator for Anonymous Inner Classes (Java 9) -----");
        
        // Before Java 9, diamond operator couldn't be used with anonymous inner classes
        // Had to specify the type arguments explicitly
        Comparator<String> oldWay = new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.length() - s2.length();
            }
        };
        
        // With Java 9, diamond operator can be used with anonymous inner classes
        Comparator<String> newWay = new Comparator<>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.length() - s2.length();
            }
        };
        
        // Testing both comparators
        List<String> words = List.of("apple", "banana", "cherry", "date");
        
        List<String> sortedOldWay = new ArrayList<>(words);
        sortedOldWay.sort(oldWay);
        
        List<String> sortedNewWay = new ArrayList<>(words);
        sortedNewWay.sort(newWay);
        
        System.out.println("Original words: " + words);
        System.out.println("Sorted by length (old way): " + sortedOldWay);
        System.out.println("Sorted by length (new way): " + sortedNewWay);
        
        // Another example with a generic class
        GenericBox<String> stringBox = new GenericBox<>("Hello");
        
        // With Java 9, can use diamond operator with anonymous subclass
        GenericBox<Integer> anonymousBox = new GenericBox<>(42) {
            @Override
            public void printInfo() {
                System.out.println("Anonymous box value: " + getValue());
            }
        };
        
        stringBox.printInfo();
        anonymousBox.printInfo();
    }
    
    // 25. Improved CompletableFuture API (Java 9)
    private static void improvedCompletableFuture() {
        System.out.println("\n----- Improved CompletableFuture API (Java 9) -----");
        
        // New factory methods (Java 9)
        CompletableFuture<String> failedFuture = 
            CompletableFuture.failedFuture(
                new RuntimeException("Simulated failure")
            );
        
        System.out.println("Created a failed future");
        
        // New instance methods (Java 9)
        CompletableFuture<String> future = 
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Executing in thread: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(100);  // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return "Task result";
            });
        
        // New timeout methods (Java 9)
        try {
            String result = future.orTimeout(1, TimeUnit.SECONDS)
                                 .join();
            System.out.println("Task completed with result: " + result);
            
            // completeOnTimeout example
            CompletableFuture<String> slowFuture = 
                CompletableFuture.supplyAsync(() -> {
                    try {
                        Thread.sleep(500);  // Slow operation
                        return "Slow result";
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return "Interrupted";
                    }
                });
            
            String timeoutResult = slowFuture
                .completeOnTimeout("Timeout result", 100, TimeUnit.MILLISECONDS)
                .join();
            
            System.out.println("completeOnTimeout result: " + timeoutResult);
            
            // Delayed executor (Java 9)
            CompletableFuture<String> delayedFuture = 
                CompletableFuture.supplyAsync(() -> "Initial")
                    .thenApplyAsync(
                        s -> s + " -> Delayed", 
                        CompletableFuture.delayedExecutor(
                            200, TimeUnit.MILLISECONDS
                        )
                    );
            
            String delayedResult = delayedFuture.join();
            System.out.println("Delayed executor result: " + delayedResult);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Copy methods (Java 12)
        CompletableFuture<String> original = 
            CompletableFuture.completedFuture("Original");
        
        CompletableFuture<String> copy = original.copy();
        
        System.out.println("Original future: " + original.join());
        System.out.println("Copy future: " + copy.join());
    }
    
    // 26. Static Walking API (Files.walk) Enhancements (Java 9)
    private static void staticWalkingAPI() {
        System.out.println("\n----- Static Walking API Enhancements (Java 9) -----");
        
        try {
            // Create a temporary directory structure
            Path tempDir = Files.createTempDirectory("walk-demo");
            Path subDir1 = Files.createDirectory(tempDir.resolve("subdir1"));
            Path subDir2 = Files.createDirectory(tempDir.resolve("subdir2"));
            
            // Create some files
            Files.writeString(tempDir.resolve("file1.txt"), "File 1 content");
            Files.writeString(subDir1.resolve("file2.txt"), "File 2 content");
            Files.writeString(subDir2.resolve("file3.txt"), "File 3 content");
            
            System.out.println("Created temporary directory structure at: " + tempDir);
            
            // Java 8 walk API usage
            System.out.println("\nUsing Files.walk to traverse directory:");
            Files.walk(tempDir)
                .forEach(path -> System.out.println("  " + path));
            
            // Java 9 enhancement: try-with-resources with Stream
            System.out.println("\nUsing Files.walk with try-with-resources (Java 9):");
            try (Stream<Path> pathStream = Files.walk(tempDir)) {
                pathStream.forEach(path -> {
                    try {
                        String type = Files.isDirectory(path) ? "DIR" : "FILE";
                        System.out.printf("  [%s] %s%n", type, path.getFileName());
                    } catch (Exception e) {
                        System.out.println("Error processing path: " + e.getMessage());
                    }
                });
            }
            
            // Java 9 enhancement: Better filtering with takeWhile
            System.out.println("\nUsing Files.walk with takeWhile to limit traversal depth:");
            try (Stream<Path> pathStream = Files.walk(tempDir)) {
                pathStream
                    .filter(p -> !p.equals(tempDir))  // Exclude root directory
                    .takeWhile(p -> p.getNameCount() - tempDir.getNameCount() <= 1)  // Only immediate children
                    .forEach(path -> System.out.println("  " + path.getFileName()));
            }
            
            // Clean up
            Files.walk(tempDir)
                .sorted(java.util.Comparator.reverseOrder())
                .forEach(path -> {
                    try {
                        Files.delete(path);
                    } catch (Exception e) {
                        System.out.println("Error deleting: " + e.getMessage());
                    }
                });
            
            System.out.println("\nTemporary directory structure deleted.");
            
        } catch (Exception e) {
            System.out.println("Error in walking API demo: " + e.getMessage());
        }
    }
    
    // 27. Compact String Storage (Java 9) - Informational Only
    private static void compactStringStorage() {
        System.out.println("\n----- Compact String Storage (Java 9) -----");
        
        // Information about the feature (no direct API)
        System.out.println("Java 9 introduced compact string storage which is internal to the JVM.");
        System.out.println("Before Java 9, all String objects used UTF-16 encoding (2 bytes per char).");
        System.out.println("After Java 9, String objects use a more compact representation:");
        System.out.println("- Latin-1/ISO-8859-1 (1 byte per char) when possible");
        System.out.println("- UTF-16 (2 bytes per char) when needed for characters outside Latin-1");
        System.out.println("This optimization is transparent to developers and can reduce memory usage by up to 50%.");
        
        // nstration of memory savings
        Runtime runtime = Runtime.getRuntime();
        
        // Create a large number of ASCII-only strings
        System.out.println("\nCreating 1,000,000 ASCII strings...");
        System.gc();  // Request garbage collection
        long beforeMem = runtime.totalMemory() - runtime.freeMemory();
        
        String[] strings = new String[1_000_000];
        for (int i = 0; i < strings.length; i++) {
            strings[i] = "Hello" + i;  // ASCII only
        }
        
        System.gc();  // Request garbage collection
        long afterMem = runtime.totalMemory() - runtime.freeMemory();
        
        System.out.println("Memory used: " + (afterMem - beforeMem) / (1024 * 1024) + " MB");
        System.out.println("In Java 9+, this uses approximately half the memory compared to Java 8.");
    }
    
    // 28. Local Variable Type Inference (Java 10)
    private static void localVariableTypeInference() {
        System.out.println("\n----- Local Variable Type Inference (Java 10) -----");
        
        // Before Java 10
        String name = "John";
        List<String> names = new ArrayList<>();
        Map<String, Integer> ages = new HashMap<>();
        
        // Java 10 var keyword
        var inferredName = "John";
        var inferredNames = new ArrayList<String>();
        var inferredAges = new HashMap<String, Integer>();
        
        System.out.println("Type of inferredName: " + inferredName.getClass().getName());
        System.out.println("Type of inferredNames: " + inferredNames.getClass().getName());
        System.out.println("Type of inferredAges: " + inferredAges.getClass().getName());
        
        // var with more complex types
        var numbers = List.of(1, 2, 3, 4, 5);
        var sum = numbers.stream().mapToInt(i -> i).sum();
        System.out.println("Sum of numbers: " + sum);
        
        // var in for loops
        System.out.println("\nUsing var in for loops:");
        for (var i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // var with try-with-resources
        try (var input = new java.io.StringReader("Hello, var!")) {
            var buffer = new char[20];
            var charsRead = input.read(buffer);
            System.out.println("Read " + charsRead + " chars: " + new String(buffer, 0, charsRead));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // var with lambda (Note: cannot use var for lambda parameter types prior to Java 11)
        Function<String, Integer> strLength = s -> s.length();
        
        // Java 11 enhanced var for lambda parameters
        BiFunction<String, String, String> concat = 
            (var s1, var s2) -> s1 + s2;
        
        System.out.println("\nUsing var with lambda (Java 11): " + 
            concat.apply("Hello, ", "var!"));
    }
    
    // 29. Hidden Classes (Java 15) - Informational
    private static void hiddenClasses() {
        System.out.println("\n----- Hidden Classes (Java 15) -----");
        
        System.out.println("Hidden Classes (JEP 371) provides a way to define classes that cannot be");
        System.out.println("discovered by the normal class lookup mechanism.");
        
        System.out.println("\nMain benefits of Hidden Classes:");
        System.out.println("1. They're designed for frameworks that generate classes at runtime");
        System.out.println("2. They can be unloaded independently of other classes");
        System.out.println("3. They can't be linked by other classes");
        
        System.out.println("\nExample of where Hidden Classes are used:");
        System.out.println("- JVM languages like Kotlin or Groovy");
        System.out.println("- Java Proxies");
        System.out.println("- JIT compilers");
        System.out.println("- Frameworks like Spring or Hibernate");
        
        // Basic demo of API usage
        System.out.println("\nAPI Usage (snippet, not meant to be executed):");
        System.out.println("byte[] classBytes = ... // class file bytes");
        System.out.println("var lookup = MethodHandles.lookup();");
        System.out.println("var hiddenClass = lookup.defineHiddenClass(");
        System.out.println("    classBytes,");
        System.out.println("    true, // make the class dynamically unloadable");
        System.out.println("    MethodHandles.Lookup.ClassOption.NESTMATE");
        System.out.println(");");
        System.out.println("Class<?> clazz = hiddenClass.lookupClass();");
    }
    
    // 30. Vector API (Java 17) - Incubator API
    private static void vectorAPI() {
        System.out.println("\n----- Vector API (Java 17) - Incubator -----");
        
        System.out.println("The Vector API (incubator in Java 17) provides a way to express vector computations");
        System.out.println("that reliably compile at runtime to optimal vector hardware instructions.");
        
        System.out.println("\nBasic Vector API usage:");
        
        try {
            // Note: Vector API is in a different package in different Java versions
            // This example uses reflection to check if the API is available
            // and will provide information even if not
            
            boolean isVectorApiAvailable = false;
            Class<?> vectorClass = null;
            
            try {
                // Try to load Vector class (different packages in different Java versions)
                try {
                    vectorClass = Class.forName("jdk.incubator.vector.Vector");
                } catch (ClassNotFoundException e) {
                    try {
                        vectorClass = Class.forName("jdk.incubator.vector.FloatVector");
                    } catch (ClassNotFoundException e2) {
                        try {
                            vectorClass = Class.forName("jdk.vector.Vector");
                        } catch (ClassNotFoundException e3) {
                            vectorClass = Class.forName("jdk.vector.FloatVector");
                        }
                    }
                }
                
                if (vectorClass != null) {
                    isVectorApiAvailable = true;
                }
            } catch (ClassNotFoundException e) {
                // Vector API not available
            }
            
            if (isVectorApiAvailable) {
                System.out.println("Vector API is available! Here's a conceptual example:");
            } else {
                System.out.println("Vector API is not available on your current JVM setup.");
                System.out.println("To use it, you need to add JVM flag: --add-modules jdk.incubator.vector");
                System.out.println("\nHere's a conceptual example of how it would work:");
            }
            
            System.out.println("\n// Example Vector API code (conceptual):");
            System.out.println("float[] a = new float[1024];");
            System.out.println("float[] b = new float[1024];");
            System.out.println("// Initialize arrays...");
            System.out.println("");
            System.out.println("// Traditional scalar operation");
            System.out.println("for (int i = 0; i < a.length; i++) {");
            System.out.println("    a[i] = a[i] * b[i];");
            System.out.println("}");
            System.out.println("");
            System.out.println("// Vector API equivalent");
            System.out.println("var species = FloatVector.SPECIES_PREFERRED;");
            System.out.println("for (int i = 0; i < a.length; i += species.length()) {");
            System.out.println("    var va = FloatVector.fromArray(species, a, i);");
            System.out.println("    var vb = FloatVector.fromArray(species, b, i);");
            System.out.println("    va.mul(vb).intoArray(a, i);");
            System.out.println("}");
            
        } catch (Exception e) {
            System.out.println("Error demonstrating Vector API: " + e.getMessage());
        }
    }
    
    // 31. Code Snippets in Java API Documentation (Java 18)
    private static void codeSnippets() {
        System.out.println("\n----- Code Snippets in Java API Documentation (Java 18) -----");
        
        System.out.println("Java 18 introduced a new '@snippet' tag for JavaDoc to better include and format");
        System.out.println("code examples in API documentation.");
        
        System.out.println("\nExample of how a method would be documented using @snippet:");
        System.out.println("/**");
        System.out.println(" * Calculates the sum of two numbers.");
        System.out.println(" *");
        System.out.println(" * @param a first number");
        System.out.println(" * @param b second number");
        System.out.println(" * @return the sum of a and b");
        System.out.println(" *");
        System.out.println(" * @snippet:");
        System.out.println(" * int result = MathUtils.add(5, 3);");
        System.out.println(" * System.out.println(result); // Prints: 8");
        System.out.println(" */");
        System.out.println("public static int add(int a, int b) {");
        System.out.println("    return a + b;");
        System.out.println("}");
        
        System.out.println("\nFeatures of the new snippet tag:");
        System.out.println("- Improved formatting with syntax highlighting");
        System.out.println("- Better error checking during compilation");
        System.out.println("- Support for external snippet files");
        System.out.println("- Region highlighting within snippets");
        System.out.println("- Automatic formatting of code blocks");
    }
}
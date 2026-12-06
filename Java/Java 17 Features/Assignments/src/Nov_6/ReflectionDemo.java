package Nov_6;

import java.lang.reflect.*;
import java.util.Scanner;

public class ReflectionDemo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Taking user input
            System.out.println("Enter the name of the explorer:");
            String name = scanner.nextLine();

            System.out.println("Enter the age of the explorer:");
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.println("Enter the name of the adventure:");
            String adventureName = scanner.nextLine();

            System.out.println("Enter the difficulty level of the adventure (1-10):");
            int difficulty = scanner.nextInt();

            // Create an instance of the Adventure record
            Adventure adventure = new Adventure(adventureName, difficulty);

            // Load the DoraExplorer class
            Class<?> explorerClass = Class.forName("DoraExplorer");

            // Get the constructor of DoraExplorer class
            Constructor<?> constructor = explorerClass.getConstructor(String.class, int.class, Adventure.class);

            // Create a new instance using the constructor
            Object explorer = constructor.newInstance(name, age, adventure);

            // Call the explore method using reflection
            Method exploreMethod = explorerClass.getMethod("explore");
            exploreMethod.invoke(explorer);

            // Access the private field 'name' and modify it
            Field nameField = explorerClass.getDeclaredField("name");
            nameField.setAccessible(true);
            nameField.set(explorer, "Dora the Explorer");

            // Call the explore method again to see the changes
            exploreMethod.invoke(explorer);

            // Get the adventure using the getter method
            Method getAdventureMethod = explorerClass.getMethod("getAdventure");
            Adventure updatedAdventure = (Adventure) getAdventureMethod.invoke(explorer);

            // Print the updated adventure details
            System.out.println("Adventure Name: " + updatedAdventure.name());
            System.out.println("Adventure Difficulty: " + updatedAdventure.difficulty());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

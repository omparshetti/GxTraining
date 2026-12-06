package Nov_6;



public class DoraExplorer {
    private String name;
    private int age;
    private Adventure adventure;

    public DoraExplorer(String name, int age, Adventure adventure) {
        this.name = name;
        this.age = age;
        this.adventure = adventure;
    }

    public void explore() {
        System.out.println(name + " is exploring " + adventure.name() + " with difficulty level " + adventure.difficulty());
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Adventure getAdventure() {
        return adventure;
    }

    public void setAdventure(Adventure adventure) {
        this.adventure = adventure;
    }
}


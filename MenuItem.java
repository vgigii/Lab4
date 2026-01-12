// This is an abstract class for all menu items
// It is the parent class that Burrito and Bowl come from
public abstract class MenuItem implements Discountable {

    // These variables are private to protect the data
    private String name;
    private int calories;

    // Protected means child classes can use this
    protected double price;

    // This constructor is used by child classes with super()
    public MenuItem(String name, int calories, double price) {
        this.name = name;
        this.calories = calories;
        this.price = price;
    }

    // Returns the name of the menu item
    public String getName() {
        return name;
    }

    // Returns the calorie count
    public int getCalories() {
        return calories;
    }

    // Returns the price
    public double getPrice() {
        return price;
    }

    // Allows calories to be changed
    public void setCalories(int calories) {
        this.calories = calories;
    }

    // Displays basic information about the menu item
    public void displayInfo() {
        System.out.println(name + " | Calories: " + calories + " | $" + price);
    }

    // This method comes from the Discountable interface
    @Override
    public void applyDiscount(double percent) {
        price -= price * (percent / 100);
    }
}


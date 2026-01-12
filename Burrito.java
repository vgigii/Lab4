// Burrito is a type of MenuItem
// It extends MenuItem which means it inherits its variables and methods
public class Burrito extends MenuItem {

    // These are specific to a burrito
    private String tortillaType;
    private int spiceLevel;

    // Constructor for Burrito
    // super() sends information up to MenuItem
    public Burrito(String name, int calories, double price,
                   String tortillaType, int spiceLevel) {
        super(name, calories, price);
        this.tortillaType = tortillaType;
        this.spiceLevel = spiceLevel;
    }

    // Prints a message saying the burrito is being wrapped
    public void wrapBurrito() {
        System.out.println("Wrapping a " + tortillaType + " tortilla burrito with spice level " + spiceLevel);
    }

    // Adds an ingredient to the burrito
    public void addIngredient(String ingredient) {
        System.out.println("Added " + ingredient);
    }
}


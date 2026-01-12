// ChickenBurrito is a specific type of Burrito
// This shows multi-level inheritance (MenuItem -> Burrito -> ChickenBurrito)
public class ChickenBurrito extends Burrito {

    // Marinade type is only for chicken burritos
    private String marinadeType;

    // Constructor passes values to the Burrito constructor
    public ChickenBurrito(String name, int calories, double price, String tortillaType, int spiceLevel, String marinadeType) {
        super(name, calories, price, tortillaType, spiceLevel);
        this.marinadeType = marinadeType;
    }

    // Method that only chicken burritos have
    public void grillChicken() {
        System.out.println("Grilling chicken with " + marinadeType);
    }
}

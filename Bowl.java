
// Bowl is another type of MenuItem
// It also extends MenuItem just like Burrito
public class Bowl extends MenuItem {

    // These variables describe the bowl
    private String base;
    private boolean isDoubleProtein;

    // Constructor for Bowl
    // super() sends the shared values to MenuItem
    public Bowl(String name, int calories, double price,
                String base, boolean isDoubleProtein) {
        super(name, calories, price);
        this.base = base;
        this.isDoubleProtein = isDoubleProtein;
    }

    // Prints a message saying the bowl is being mixed
    public void mixBowl() {
        System.out.println("Mixing bowl with base: " + base);
    }

    // Turns double protein on or off
    public void toggleDoubleProtein() {
        isDoubleProtein = !isDoubleProtein;
    }
}


// VeggieBowl is a child class of Bowl
public class VeggieBowl extends Bowl {

    // Keeps track of whether extra guac was added
    private boolean extraGuac;

    // Constructor sends values to the Bowl constructor
    public VeggieBowl(String name, int calories, double price, String base, boolean isDoubleProtein, boolean extraGuac) {
        super(name, calories, price, base, isDoubleProtein);
        this.extraGuac = extraGuac;
    }

    // Method only veggie bowls have
    public void addVeggies() {
        System.out.println("Adding veggies");
        if (extraGuac) {
            System.out.println("Extra guac added");
        }
    }
}


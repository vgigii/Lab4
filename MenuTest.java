import java.util.ArrayList;

// This class is used to test that everything works
public class MenuTest {

    public static void main(String[] args) {

        // MenuItem references pointing to child objects
        // This shows polymorphism
        MenuItem item1 = new ChickenBurrito(
                "Chicken Burrito", 850, 9.99,
                "Flour", 3, "Chipotle"
        );

        MenuItem item2 = new VeggieBowl(
                "Veggie Bowl", 650, 8.49,
                "Rice", false, true
        );

        // instanceof checks to prove the object types
        System.out.println(item1 instanceof MenuItem);
        System.out.println(item1 instanceof Burrito);
        System.out.println(item2 instanceof Bowl);

        // Calling methods that were inherited
        item1.displayInfo();
        item2.displayInfo();

        // Applying a discount using the interface method
        item1.applyDiscount(10);

        // ArrayList that stores MenuItem objects
        ArrayList<MenuItem> menu = new ArrayList<>();
        menu.add(item1);
        menu.add(item2);

        // Loop through the list and print info for each item
        for (MenuItem item : menu) {
            item.displayInfo();
        }
    }
}
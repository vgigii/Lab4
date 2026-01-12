// This interface is used to show that an item can have a discount
// Any class that uses this interface must have an applyDiscount method
public interface Discountable {
    // This method will reduce the price by a certain percent
    void applyDiscount(double percent);
}
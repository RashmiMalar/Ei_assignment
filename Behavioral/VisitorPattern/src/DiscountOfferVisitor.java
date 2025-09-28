// Visitor 2: Discount Offer
public class DiscountOfferVisitor implements MenuVisitor {
    @Override
    public void visit(FoodItem food) {
        System.out.println(food.getName() + " → Discounted Price: ₹" + (food.getPrice() * 0.9));
    }

    @Override
    public void visit(BeverageItem beverage) {
        double discount = beverage.isAlcoholic() ? 0.95 : 0.85;
        System.out.println(beverage.getName() + " → Discounted Price: ₹" + (beverage.getPrice() * discount));
    }

    @Override
    public void visit(DessertItem dessert) {
        System.out.println(dessert.getName() + " → Special Dessert Offer Price: ₹" + (dessert.getPrice() * 0.8));
    }
}
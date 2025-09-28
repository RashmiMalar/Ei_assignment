public interface MenuVisitor {
    void visit(FoodItem food);
    void visit(BeverageItem beverage);
    void visit(DessertItem dessert);
}

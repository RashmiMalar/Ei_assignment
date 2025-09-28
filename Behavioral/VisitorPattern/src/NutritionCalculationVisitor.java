// Visitor 1: Nutrition Calculator
public class NutritionCalculationVisitor implements MenuVisitor {
    @Override
    public void visit(FoodItem food) {
        System.out.println(food.getName() + " has " + food.getCalories() + " calories.");
    }

    @Override
    public void visit(BeverageItem beverage) {
        if (beverage.isAlcoholic())
            System.out.println(beverage.getName() + " (Alcoholic) – handle responsibly.");
        else
            System.out.println(beverage.getName() + " is a refreshing non-alcoholic drink.");
    }

    @Override
    public void visit(DessertItem dessert) {
        System.out.println(dessert.getName() + " contains " + dessert.getSugarContent() + "g sugar.");
    }
}
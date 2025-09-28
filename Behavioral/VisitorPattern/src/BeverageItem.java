public class BeverageItem implements MenuItem {
    private String name;
    private double price;
    private boolean alcoholic;

    public BeverageItem(String name, double price, boolean alcoholic) {
        this.name = name;
        this.price = price;
        this.alcoholic = alcoholic;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAlcoholic() { return alcoholic; }

    @Override
    public void accept(MenuVisitor visitor) {
        visitor.visit(this);
    }
}
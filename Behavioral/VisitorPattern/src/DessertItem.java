public class DessertItem implements MenuItem {
    private String name;
    private double price;
    private int sugarContent; // grams

    public DessertItem(String name, double price, int sugarContent) {
        this.name = name;
        this.price = price;
        this.sugarContent = sugarContent;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getSugarContent() { return sugarContent; }

    @Override
    public void accept(MenuVisitor visitor) {
        visitor.visit(this);
    }
}
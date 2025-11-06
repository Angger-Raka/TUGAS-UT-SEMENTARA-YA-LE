public class Menu {
    private String name;
    private double price;
    private String category;

    public Menu(String name, double price, String category){
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName(){
        return this.name;
    }

    public String getPrice(){
        return this.price;
    }

    public String getCategory(){
        return this.category;
    }

    public void setPrice(double price){
        return this.price = price;
    }
}
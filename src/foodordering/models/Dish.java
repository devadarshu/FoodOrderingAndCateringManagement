package foodordering.models;

/**
 * Dish model used in UI and DAO.
 * Note: this class includes 'id' to keep DB reference.
 */
public class Dish {
    private int id;
    private String name;
    private String description;
    private double price;
    private String imagePath;

    public Dish() {}

    public Dish(int id, String name, String description, double price, String imagePath) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imagePath = imagePath;
    }

    public Dish(String name, String description, double price, String imagePath) {
        this(-1, name, description, price, imagePath);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getImagePath() { return imagePath; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(double price) { this.price = price; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}

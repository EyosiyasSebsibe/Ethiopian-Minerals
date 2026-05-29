public class Gemstone extends Mineral {
    private String color;

    public Gemstone(String name, String location, String mineralType, String color) {
        super(name, location, mineralType);
        this.color = color;
    }

     public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (!color.isEmpty()) {
            this.color = color;
        }
    }
    //Overriding
     @Override
    public void displayInfo() {
        System.out.println("=== Gemstone Information ===");
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Type: " + getMineralType());
        System.out.println("Color: " + color);
    }
}

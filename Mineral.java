public class Mineral {

    private String name;
    private String location;
    private String mineralType;

    public Mineral(String name, String location, String mineralType) {
        this.name = name;
        this.location = location;
        this.mineralType = mineralType;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getMineralType() {
        return mineralType;
    }

    public void setName(String name) {
        if (!name.isEmpty()) {
            this.name = name;
        }
    }

    public void setLocation(String location) {
        if (!location.isEmpty()) {
            this.location = location;
        }
    }

    public void setMineralType(String mineralType) {
        if (!mineralType.isEmpty()) {
            this.mineralType = mineralType;
        }
    }

    // Method for polymorphism
    public void displayInfo() {
        System.out.println("Mineral Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Type: " + mineralType);
    }
}
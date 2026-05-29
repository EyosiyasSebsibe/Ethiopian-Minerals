public class IndustrialMineral extends Mineral{
     private String usage;

    public IndustrialMineral(String name, String location, String mineralType, String usage) {
        super(name, location, mineralType);
        this.usage = usage;
    }

    public String getUsage() {
        return usage;
    }

    public void setUsage(String usage) {
        if (!usage.isEmpty()) {
            this.usage = usage;
        }
    }

     @Override
    public void displayInfo() {
        System.out.println("=== Industrial Mineral Information ===");
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Type: " + getMineralType());
        System.out.println("Usage: " + usage);
    }
}

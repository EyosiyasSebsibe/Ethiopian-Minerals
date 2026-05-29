import java.util.ArrayList;

public class MineralDatabase {

    private ArrayList<Mineral> minerals = new ArrayList<>();

    // Add mineral
    public void addMineral(Mineral mineral) {
        minerals.add(mineral);
    }


    public void displayAllMinerals() {

        if (minerals.isEmpty()) {
            System.out.println("No minerals recorded.");
            return;
        }

        for (Mineral mineral : minerals) {
            mineral.displayInfo();
            System.out.println();
        }
    }


    public boolean searchMineral(String mineralName) {

        for (Mineral mineral : minerals) {
            if (mineral.getName().equalsIgnoreCase(mineralName)) {
                return true;
            }
        }
        return false;
    }


    public void searchMineral(String mineralName, boolean display) {

        boolean found = false;

        for (Mineral mineral : minerals) {
            if (mineral.getName().equalsIgnoreCase(mineralName)) {

                if (display) {
                    mineral.displayInfo();
                }

                found = true;
            }
        }

        if (!found) {
            System.out.println("Mineral not found.");
        }
    }
}
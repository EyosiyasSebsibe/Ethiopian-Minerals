import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        MineralDatabase database = new MineralDatabase();

     
        database.addMineral(
                new Gemstone("Opal", "Wollo", "Gemstone", "Multi-color")
        );

        database.addMineral(
                new Gemstone("Emerald", "Shakiso", "Gemstone", "Green")
        );

        database.addMineral(
                new IndustrialMineral("Gold", "Benishangul-Gumuz", "Industrial Mineral", "Jewelry and Investment")
        );

        database.addMineral(
                new IndustrialMineral("Tantalum", "Kenticha", "Industrial Mineral", "Electronics")
        );

        int choice = 0;

        do {

            try {

                System.out.println("\n===== Ethiopian Mineral Information System =====");
                System.out.println("1. View Minerals");
                System.out.println("2. Search Mineral");
                System.out.println("3. Report New Discovery");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        database.displayAllMinerals();
                        break;

                    case 2:

                        System.out.print("Enter mineral name: ");
                        String searchName = input.nextLine();

                        database.searchMineral(searchName, true);

                        break;

                    case 3:

                        try {

                            System.out.print("Reporter Name: ");
                            String reporter = input.nextLine();

                            System.out.print("Mineral Name: ");
                            String mineralName = input.nextLine();

                            // Check duplicate
                            if (database.searchMineral(mineralName)) {

                                System.out.println("Mineral already exists in database.");

                            } else {

                                System.out.print("Location Found: ");
                                String location = input.nextLine();

                                System.out.print("Mineral Category: ");
                                String type = input.nextLine();

                                if (mineralName.isEmpty() || location.isEmpty() || type.isEmpty()) {
                                    throw new Exception("Fields cannot be empty.");
                                }
                                

                                Mineral newMineral = new Mineral(
                                        mineralName,
                                        location,
                                        type
                                );

                                database.addMineral(newMineral);

                                UserReport report = new UserReport(
                                        reporter,
                                        mineralName
                                );

                                report.displayReport();

                                System.out.println("New mineral added successfully.");
                            }

                        } catch (Exception e) {
                            System.out.println("Error while reporting discovery: " + e.getMessage());
                        }

                        break;

                    case 4:

                        System.out.println("Exiting system...");
                        break;

                    default:

                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {

                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                input.nextLine(); // clears wrong input
                choice = 0;
            }

        } while (choice != 4);

        input.close();
    }
}
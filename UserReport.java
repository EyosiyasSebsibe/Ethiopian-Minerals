public class UserReport {

    private String reporterName;
    private String mineralName;

    public UserReport(String reporterName, String mineralName) {
        this.reporterName = reporterName;
        this.mineralName = mineralName;
    }

    public String getReporterName() {
        return reporterName;
    }

    public String getMineralName() {
        return mineralName;
    }

    public void displayReport() {
        System.out.println(reporterName + " reported a new mineral: " + mineralName);
    }
}
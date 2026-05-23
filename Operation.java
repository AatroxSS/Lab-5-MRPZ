public class Operation {
    private String type;
    private double amount;
    private String date;

    public Operation(String type, double amount, String date) {
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void printOperation() {
        System.out.printf("%-15s | %-12.2f | %-10s%n", type, amount, date);
    }
}

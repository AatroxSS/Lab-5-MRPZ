import java.util.ArrayList;
import java.util.List;

class Account {
    private String accountNumber;
    private String ownerName;
    private List<Operation> operations;

    public Account(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.operations = new ArrayList<>();
    }

    public void addOperation(String type, double amount, String date) {
        // Створення об'єкта внутрішнього класу
        Operation newOp = new Operation(type, amount, date);
        operations.add(newOp);
        System.out.println("[УСПІХ] Операцію додано до рахунку.");
    }

    public void printAccountInfo() {
        System.out.println("\n==========================================");
        System.out.println("РАХУНОК: " + accountNumber + " | ВЛАСНИК: " + ownerName);
        System.out.println("==========================================");
        if (operations.isEmpty()) {
            System.out.println("Немає зареєстрованих операцій.");
        } else {
            System.out.printf("%-15s | %-12s | %-10s%n", "Тип операції", "Сума (грн)", "Дата");
            System.out.println("------------------------------------------");
            for (Operation op : operations) {
                op.printOperation();
            }
        }
        System.out.println("==========================================\n");
    }

    public void searchOperationsByType(String searchType) {
        System.out.println("--- РЕЗУЛЬТАТИ ПОШУКУ ЗА ТИПОМ: '" + searchType + "' ---");
        boolean found = false;

        for (Operation op : operations) {
            if (op.getType().equalsIgnoreCase(searchType)) {
                op.printOperation();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Операцій такого типу не знайдено.");
        }
        System.out.println("------------------------------------------");
    }
}

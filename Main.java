import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Створення нового рахунку...");
        System.out.print("Введіть номер рахунку: ");
        String accNum = scanner.nextLine();
        System.out.print("Введіть ім'я власника (ПІБ): ");
        String owner = scanner.nextLine();

        Account myAccount = new Account(accNum, owner);

        System.out.println("\nВведення операцій по рахунку.");
        System.out.print("Скільки операцій ви хочете додати? ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.println("\nОперація #" + (i + 1));
            System.out.print("Введіть тип (зняття, платіж, надходження): ");
            String type = scanner.nextLine();

            System.out.print("Введіть суму: ");
            double amount = Double.parseDouble(scanner.nextLine());

            System.out.print("Введіть дату (наприклад, 12.05.2026): ");
            String date = scanner.nextLine();

            myAccount.addOperation(type, amount, date);
        }

        myAccount.printAccountInfo();

        System.out.println("ПОШУК ІНФОРМАЦІЇ");
        System.out.print("Введіть тип операції для пошуку (наприклад, зняття): ");
        String searchType = scanner.nextLine();

        myAccount.searchOperationsByType(searchType);

        scanner.close();
        System.out.println("\n[ІНФО] Роботу програми завершено.");
    }
}

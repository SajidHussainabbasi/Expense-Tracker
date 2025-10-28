package app;

import model.Expense;
import service.ExpenseService;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class App {
    private static final ExpenseService service = new ExpenseService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nExpense Tracker");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addExpense(sc);
                case 2 -> viewExpenses();
                case 3 -> updateExpense(sc);
                case 4 -> deleteExpense(sc);
                case 5 -> {
                    System.out.println("Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addExpense(Scanner sc) {
        System.out.print("Category: ");
        String cat = sc.nextLine();
        System.out.print("Amount: ");
        BigDecimal amt = sc.nextBigDecimal();
        System.out.print("Date (YYYY-MM-DD): ");
        Date date = Date.valueOf(sc.next());
        service.addExpense(new Expense(cat, amt, date));
    }

    private static void viewExpenses() {
        List<Expense> expenses = service.getAllExpenses();
        expenses.forEach(System.out::println);
    }

    private static void updateExpense(Scanner sc) {
        System.out.print("Expense ID: ");
        int id = sc.nextInt();
        System.out.print("New Amount: ");
        double amt = sc.nextDouble();
        service.updateExpense(id, amt);
    }

    private static void deleteExpense(Scanner sc) {
        System.out.print("Expense ID: ");
        int id = sc.nextInt();
        service.deleteExpense(id);
    }
}


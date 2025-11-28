package com.example.moneyflux;

import com.example.moneyflux.model.Expense;
import com.example.moneyflux.model.Saving;
import com.example.moneyflux.service.ExpenseService;
import com.example.moneyflux.service.SavingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class MoneyFluxApplication implements CommandLineRunner {

    private final ExpenseService expenseService;
    private final SavingService savingService;
    private final Scanner scanner = new Scanner(System.in);

    public MoneyFluxApplication(ExpenseService expenseService, SavingService savingService) {
        this.expenseService = expenseService;
        this.savingService = savingService;
    }

    public static void main(String[] args) {
        SpringApplication.run(MoneyFluxApplication.class, args);
    }

    @Override
    public void run(String... args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== MoneyFlux Menu =====");
            System.out.println("1. Expense");
            System.out.println("2. Saving");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1 -> expenseMenu();
                case 2 -> savingMenu();
                case 3 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private void expenseMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== Expense Menu =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Back");
            System.out.print("Choose option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1 -> {
                    Expense expense = new Expense();
                    System.out.print("Amount: ");
                    expense.setAmount(scanner.nextDouble());
                    scanner.nextLine(); // consume newline
                    System.out.print("Category: ");
                    expense.setCategory(scanner.nextLine());
                    System.out.print("Description: ");
                    expense.setDescription(scanner.nextLine());
                    System.out.print("Date (yyyy-mm-dd, leave empty for today): ");
                    String date = scanner.nextLine();
                    expense.setDate(date.isBlank() ? LocalDate.now() : LocalDate.parse(date));
                    expenseService.addExpense(expense);
                    System.out.println("Expense added!");
                }
                case 2 -> {
                    List<Expense> expenses = expenseService.getAllExpenses();
                    System.out.println("ID | Date | Amount | Category | Description");
                    for (Expense e : expenses) {
                        System.out.printf("%d | %s | %.2f | %s | %s%n",
                                e.getId(), e.getDate(), e.getAmount(), e.getCategory(), e.getDescription());
                    }
                }
                case 3 -> {
                    System.out.print("Enter Expense ID to update: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    Expense expense = new Expense();
                    expense.setId(id);
                    System.out.print("Amount: ");
                    expense.setAmount(scanner.nextDouble());
                    scanner.nextLine();
                    System.out.print("Category: ");
                    expense.setCategory(scanner.nextLine());
                    System.out.print("Description: ");
                    expense.setDescription(scanner.nextLine());
                    System.out.print("Date (yyyy-mm-dd): ");
                    expense.setDate(LocalDate.parse(scanner.nextLine()));
                    expenseService.updateExpense(expense);
                    System.out.println("Expense updated!");
                }
                case 4 -> {
                    System.out.print("Enter Expense ID to delete: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    expenseService.deleteExpense(id);
                    System.out.println("Expense deleted!");
                }
                case 5 -> running = false;
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private void savingMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== Saving Menu =====");
            System.out.println("1. Add Saving");
            System.out.println("2. View All Savings");
            System.out.println("3. Update Saving");
            System.out.println("4. Delete Saving");
            System.out.println("5. Back");
            System.out.print("Choose option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1 -> {
                    Saving saving = new Saving();
                    System.out.print("Amount: ");
                    saving.setAmount(scanner.nextDouble());
                    scanner.nextLine();
                    System.out.print("Source: ");
                    saving.setSource(scanner.nextLine());
                    System.out.print("Date (yyyy-mm-dd, leave empty for today): ");
                    String date = scanner.nextLine();
                    saving.setDate(date.isBlank() ? LocalDate.now() : LocalDate.parse(date));
                    savingService.addSaving(saving);
                    System.out.println("Saving added!");
                }
                case 2 -> {
                    List<Saving> savings = savingService.getAllSavings();
                    System.out.println("ID | Date | Amount | Source");
                    for (Saving s : savings) {
                        System.out.printf("%d | %s | %.2f | %s%n",
                                s.getId(), s.getDate(), s.getAmount(), s.getSource());
                    }
                }
                case 3 -> {
                    System.out.print("Enter Saving ID to update: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    Saving saving = new Saving();
                    saving.setId(id);
                    System.out.print("Amount: ");
                    saving.setAmount(scanner.nextDouble());
                    scanner.nextLine();
                    System.out.print("Source: ");
                    saving.setSource(scanner.nextLine());
                    System.out.print("Date (yyyy-mm-dd): ");
                    saving.setDate(LocalDate.parse(scanner.nextLine()));
                    savingService.updateSaving(saving);
                    System.out.println("Saving updated!");
                }
                case 4 -> {
                    System.out.print("Enter Saving ID to delete: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    savingService.deleteSaving(id);
                    System.out.println("Saving deleted!");
                }
                case 5 -> running = false;
                default -> System.out.println("Invalid option!");
            }
        }
    }
}

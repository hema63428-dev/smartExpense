package app;

import service.*;
import entity.*;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseService es = new ExpenseService();
        BudgetService bs = new BudgetService();

        while (true) {

            System.out.println("\n1.Set Budget\n2.View Budget");
            System.out.println("3.Add Expense\n4.View Expenses\n5.Update Expense\n6.Delete Expense");
            System.out.println("7.Category Wise Total\n8.Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Budget: ");
                    bs.set(sc.nextDouble());
                    break;

                case 2:
                    bs.view();
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Title: ");
                    String t = sc.nextLine();

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();

                    es.add(new Expense(t, amt, cat));
                    break;

                case 4:
                    es.view();
                    break;

                case 5:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String nt = sc.nextLine();

                    System.out.print("Amount: ");
                    double na = sc.nextDouble();

                    sc.nextLine();
                    System.out.print("Category: ");
                    String nc = sc.nextLine();

                    es.update(new Expense(id, nt, na, nc));
                    break;

                case 6:
                    System.out.print("ID: ");
                    es.delete(sc.nextInt());
                    break;

                case 7:
                    es.showCategoryWise();
                    break;

                case 8:
                    System.exit(0);
            }
        }
    }
}
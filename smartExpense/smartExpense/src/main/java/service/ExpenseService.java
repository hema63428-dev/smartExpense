package service;

import repository.ExpenseRepository;
import repository.BudgetRepository;
import entity.Expense;

public class ExpenseService {

    ExpenseRepository er = new ExpenseRepository();
    BudgetRepository br = new BudgetRepository();

    public void add(Expense e) {
        er.addExpense(e);

        double total = er.getTotalExpense();
        double budget = br.getBudget();

        if (total > budget) {
            System.out.println("⚠ Budget Exceeded!");
        }
    }

    public void view() { er.viewExpenses(); }
    public void update(Expense e) { er.updateExpense(e); }
    public void delete(int id) { er.deleteExpense(id); }

    public void showCategoryWise() {
        er.categoryWiseTotal();
    }
}
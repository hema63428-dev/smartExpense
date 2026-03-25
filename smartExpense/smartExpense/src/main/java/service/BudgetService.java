package service;

import repository.BudgetRepository;

public class BudgetService {

    BudgetRepository repo = new BudgetRepository();

    public void set(double amount) {
        repo.setBudget(amount);
    }

    public void view() {
        System.out.println("Current Budget: " + repo.getBudget());
    }
}
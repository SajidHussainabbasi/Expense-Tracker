package service;

import dao.ExpenseDAO;
import model.Expense;

import java.sql.SQLException;
import java.util.List;

public class ExpenseService {
    private final ExpenseDAO dao = new ExpenseDAO();

    public void addExpense(Expense expense) {
        try {
            dao.addExpense(expense);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Expense> getAllExpenses() {
        try {
            return dao.getAllExpenses();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateExpense(int id, double amount) {
        try {
            dao.updateExpenseAmount(id, amount);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteExpense(int id) {
        try {
            dao.deleteExpense(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

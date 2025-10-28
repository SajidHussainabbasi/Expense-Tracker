package model;

import java.math.BigDecimal;
import java.sql.Date;

public class Expense {
    private int id;
    private String category;
    private BigDecimal amount;
    private Date date;

    // Constructors
    public Expense() {}

    public Expense(String category, BigDecimal amount, Date date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    @Override
    public String toString() {
        return String.format("Expense{id=%d, category='%s', amount=%s, date=%s}",
                id, category, amount, date);
    }
}

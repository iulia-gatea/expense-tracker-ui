package org.example.expensetrackerui.model;

import com.google.gson.annotations.Expose;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.Optional;

@Data
@AllArgsConstructor
public class Expense {

    @Expose(serialize = false)
    private int id;

    @Expose
    private int expenseType;  // 0 for expense, 1 for income
    @Expose
    private LocalDate date;
    @Expose
    private double amount;
    @Expose
    private String category;
    @Expose
    private String account;
    @Expose
    private String note;
}
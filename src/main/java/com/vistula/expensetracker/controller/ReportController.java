package com.vistula.expensetracker.controller;

import com.vistula.expensetracker.dto.MonthlyReport;
import com.vistula.expensetracker.model.Transaction;
import com.vistula.expensetracker.model.TransactionType;
import com.vistula.expensetracker.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final TransactionRepository repo;

    public ReportController(TransactionRepository repo) { this.repo = repo; }

    @GetMapping("/monthly")
    public MonthlyReport monthly(@RequestParam String month) {
        YearMonth ym = YearMonth.parse(month);
        List<Transaction> list = repo.findByDateBetween(ym.atDay(1), ym.atEndOfMonth());

        BigDecimal income = sum(list, TransactionType.INCOME);
        BigDecimal expense = sum(list, TransactionType.EXPENSE);

        Map<String, BigDecimal> byCategory = new LinkedHashMap<>();
        for (Transaction t : list) {
            if (t.getCategory().getType() == TransactionType.EXPENSE) {
                byCategory.merge(t.getCategory().getName(), t.getAmount(), BigDecimal::add);
            }
        }
        return new MonthlyReport(month, income, expense, income.subtract(expense), byCategory);
    }

    private BigDecimal sum(List<Transaction> list, TransactionType type) {
        return list.stream()
                .filter(t -> t.getCategory().getType() == type)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
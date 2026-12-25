package com.vistula.expensetracker;

import com.vistula.expensetracker.model.Category;
import com.vistula.expensetracker.model.TransactionType;
import com.vistula.expensetracker.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final CategoryRepository repo;

    public DataSeeder(CategoryRepository repo) { this.repo = repo; }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;
        repo.save(new Category("Salary", TransactionType.INCOME));
        repo.save(new Category("Gift", TransactionType.INCOME));
        repo.save(new Category("Food", TransactionType.EXPENSE));
        repo.save(new Category("Transport", TransactionType.EXPENSE));
        repo.save(new Category("Entertainment", TransactionType.EXPENSE));
        repo.save(new Category("Other", TransactionType.EXPENSE));
    }
}

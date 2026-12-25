package com.vistula.expensetracker.dto;

import java.math.BigDecimal;
import java.util.Map;

public record MonthlyReport(String month, BigDecimal income, BigDecimal expense,
                            BigDecimal balance, Map<String, BigDecimal> expenseByCategory) {}
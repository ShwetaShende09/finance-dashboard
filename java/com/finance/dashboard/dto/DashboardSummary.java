package com.finance.dashboard.dto;

import java.util.List;
import com.finance.dashboard.entity.FinancialRecord;

public class DashboardSummary {

    private double totalIncome;
    private double totalExpense;
    private double netBalance;
    private List<FinancialRecord> recentTransactions;

    public DashboardSummary(double totalIncome,
                            double totalExpense,
                            double netBalance,
                            List<FinancialRecord> recentTransactions) {
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.netBalance = netBalance;
        this.recentTransactions = recentTransactions;
    }

    public double getTotalIncome() { return totalIncome; }
    public double getTotalExpense() { return totalExpense; }
    public double getNetBalance() { return netBalance; }
    public List<FinancialRecord> getRecentTransactions() { return recentTransactions; }
}

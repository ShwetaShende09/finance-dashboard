package com.finance.dashboard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import com.finance.dashboard.dto.DashboardSummary;
import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.exception.ResourceNotFoundException;
import com.finance.dashboard.repository.FinancialRecordRepository;

@Service
public class FinancialRecordService {

    @Autowired
    private FinancialRecordRepository repository;

    public FinancialRecord createRecord(FinancialRecord record) {
        return repository.save(record);
    }

    public List<FinancialRecord> getAllRecords() {
        return repository.findAll();
    }
    public DashboardSummary getDashboardSummary() {

        // get all records
        List<FinancialRecord> records = repository.findAll();

        // calculate total income
        double totalIncome = records.stream()
                .filter(r -> r.getType().equalsIgnoreCase("INCOME"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        // calculate total expense
        double totalExpense = records.stream()
                .filter(r -> r.getType().equalsIgnoreCase("EXPENSE"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        // net balance
        double netBalance = totalIncome - totalExpense;

        // latest 5 transactions
        List<FinancialRecord> recent =
                repository.findTop5ByOrderByDateDesc();

        return new DashboardSummary(
                totalIncome,
                totalExpense,
                netBalance,
                recent);
    }
    public FinancialRecord updateRecord(Long id, FinancialRecord updatedRecord) {

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found"));

        record.setAmount(updatedRecord.getAmount());
        record.setCategory(updatedRecord.getCategory());
        record.setType(updatedRecord.getType());
        record.setDescription(updatedRecord.getDescription());
        record.setDate(updatedRecord.getDate());

        return repository.save(record);
    }
    public void deleteRecord(Long id) {

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        repository.delete(record);
    }
}

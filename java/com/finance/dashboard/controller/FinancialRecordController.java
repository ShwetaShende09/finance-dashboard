package com.finance.dashboard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.finance.dashboard.dto.DashboardSummary;
import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.service.FinancialRecordService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService service;

    // ✅ Create Record
    
        @PostMapping("/records")
        public FinancialRecord createRecord(@Valid @RequestBody FinancialRecord record) {
            return service.createRecord(record);
        }
    

    // ✅ Get All Records
    @GetMapping("/records")
    public List<FinancialRecord> getAllRecords() {
        return service.getAllRecords();
    }

    // ✅ Dashboard Summary
    @GetMapping("/dashboard")
    public DashboardSummary getDashboard() {
        return service.getDashboardSummary();
    }
    @PutMapping("/records/{id}")
    public FinancialRecord updateRecord(
            @PathVariable Long id,
            @RequestBody FinancialRecord record) {

        return service.updateRecord(id, record);
    }
    @DeleteMapping("/records/{id}")
    public String deleteRecord(@PathVariable Long id) {

        service.deleteRecord(id);
        return "Record deleted successfully";
    }
    
}
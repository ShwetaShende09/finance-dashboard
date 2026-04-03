
package com.finance.dashboard.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.finance.dashboard.entity.FinancialRecord;

public interface FinancialRecordRepository
        extends JpaRepository<FinancialRecord, Long> {
	List<FinancialRecord> findTop5ByOrderByDateDesc();
	}


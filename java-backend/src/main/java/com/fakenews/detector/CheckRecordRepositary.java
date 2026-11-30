package com.fakenews.detector;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CheckRecordRepository extends JpaRepository<CheckRecord, Long> {

    List<CheckRecord> findTop20ByOrderByCheckedAtDesc();
}
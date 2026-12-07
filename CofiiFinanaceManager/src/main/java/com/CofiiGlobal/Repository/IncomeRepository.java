package com.CofiiGlobal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CofiiGlobal.Model.Income;

public interface IncomeRepository extends JpaRepository<Income, Long> {
    List<Income> findByUserId(Long userId);
}
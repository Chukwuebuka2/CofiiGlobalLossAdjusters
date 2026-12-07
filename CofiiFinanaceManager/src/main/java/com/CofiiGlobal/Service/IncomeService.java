package com.CofiiGlobal.Service;


import jakarta.persistence.EntityNotFoundException;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.CofiiGlobal.Model.Income;
import com.CofiiGlobal.Model.JobWrapper;
import com.CofiiGlobal.Repository.IncomeRepository;
import com.CofiiGlobal.Repository.JobWrapperRepo;
import com.CofiiGlobal.ServiceException.DatabaseException;
import com.CofiiGlobal.ServiceException.ResourceNotFoundException;
import com.CofiiGlobal.feign.JobManagerInterface;

import java.util.List;
import java.util.Optional;

@Service
public class IncomeService {

    @Autowired
    private IncomeRepository repository;
    
    @Autowired
    private JobManagerInterface jobinterface;


    public List<Income> findAll() {
        return repository.findAll();
    }

    public Income findById(Long id) {
        Optional<Income> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    public Income insert(Income income, long jobId) {
    	JobWrapper job = jobinterface.getJobById(jobId).getBody();
    if (job == null) {
    	throw new ResourceNotFoundException(jobId);
    }
    income.setJobId(jobId);
    
    return repository.save(income);
    }

    public Income update(Long id, Income updatedIncome) {
        try {
            Income currentIncome = repository.getReferenceById(id);
            updateIncome(currentIncome, updatedIncome);
            return repository.save(currentIncome);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    public void updateIncome(Income currentIncome, Income updatedIncome) {
        currentIncome.setTitle(updatedIncome.getTitle());
        currentIncome.setAmount(updatedIncome.getAmount());
        currentIncome.setStatus(updatedIncome.getStatus());
    }

    public void deleteById(Long id) {
        try {
            repository.deleteById(id);
        } catch (EmptyResultDataAccessException e) { // If there's no corresponding id
            throw new ResourceNotFoundException(id);
        } catch (DataIntegrityViolationException e) { // If it has associated items
            throw new DatabaseException(e.getMessage());
        }
    }

	public List<Income> findAllExpenses() {
		return repository.findAll();
	}
    
}
package com.CofiiGlobal.Service;


import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.CofiiGlobal.Model.Expense;
import com.CofiiGlobal.Repository.ExpenseRepository;
import com.CofiiGlobal.ServiceException.DatabaseException;
import com.CofiiGlobal.ServiceException.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repository;

    public List<Expense> findAll() {
        return repository.findAll();
    }

    public Expense findById(Long id) {
        Optional<Expense> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    public Expense insert(Expense expense) {
        return repository.save(expense);
    }

    public Expense update(Long id, Expense updatedExpense) {
        try {
            Expense currentExpense = repository.getReferenceById(id);
            updateExpense(currentExpense, updatedExpense);
            return repository.save(currentExpense);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    public void updateExpense(Expense currentExpense, Expense updatedExpense) {
        currentExpense.setTitle(updatedExpense.getTitle());
        currentExpense.setAmount(updatedExpense.getAmount());
        currentExpense.setStatus(updatedExpense.getStatus());
    }

    public void deleteById(Long id){
        try {
            repository.deleteById(id);
        } catch (EmptyResultDataAccessException e) { // If there's no corresponding id
            throw new ResourceNotFoundException(id);
        } catch (DataIntegrityViolationException e) { // If it has associated items
            throw new DatabaseException(e.getMessage());
        }
    }

}
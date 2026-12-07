package com.CofiiGlobal.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.CofiiGlobal.Model.Expense;
import com.CofiiGlobal.Service.ExpenseService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = { "/expenses", "/expenses/" })
@CrossOrigin(origins = "${frontend.url}")
public class ExpenseController {

    @Autowired
    private ExpenseService service;


    @GetMapping(value = "/{id}")
    public ResponseEntity<Expense> findById(@PathVariable Long id) {
        Expense obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }

    @PostMapping
    public ResponseEntity<Expense> insertExpense(@RequestBody Expense expense) {
        expense = service.insert(expense);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(expense.getId())
                .toUri();

        return ResponseEntity.created(uri).body(expense);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @RequestBody Expense updatedExpense) {
        updatedExpense = service.update(id, updatedExpense);
        return ResponseEntity.ok().body(updatedExpense);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
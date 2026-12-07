package com.CofiiGlobal.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.CofiiGlobal.Model.Income;
import com.CofiiGlobal.Service.IncomeService;

import java.util.List;

@RestController
@RequestMapping("/cofii")
@CrossOrigin
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIIN', 'fINANCE')")
public class IncomeController {

    @Autowired
    private IncomeService service;
    
    
    @GetMapping("income/all")
    public ResponseEntity<List<Income>> findAllexpenses(){
    	return new ResponseEntity<>(service.findAllExpenses(), HttpStatus.ACCEPTED);
    }
    

  
    @GetMapping( "/income/{id}")
    public ResponseEntity<Income> findById(@PathVariable Long id) {
        Income obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }

    @PostMapping ("/newincome")
    public ResponseEntity<Income> insertIncome(@RequestBody Income income, @PathVariable long jobId) {
    	
    	Income income2 = service.insert(income, jobId);

        return ResponseEntity.accepted().body(income2);
    }

    @PutMapping("/income/{id}")
    public ResponseEntity<Income> updateIncome(@PathVariable Long id, @RequestBody Income updatedIncome) {
        updatedIncome = service.update(id, updatedIncome);
        return ResponseEntity.ok().body(updatedIncome);
    }

    @DeleteMapping("/income/{id}")
    public ResponseEntity<Void> deleteIncome(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
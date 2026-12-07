package com.CofiiGlobal.Model;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_income")
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long jobId;
    private String title;
    private BigDecimal amount;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "GMT-3")
    private Instant date;
    private IncomeStatus status;
    private Category category;
    private JobWrapper job;
    private static final BigDecimal vat = new BigDecimal(7.5);
    private static final BigDecimal Hundred = new BigDecimal(100);
    @OneToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;
    public BigDecimal getVatAmount() {
    	return amount.multiply(vat).divide(Hundred);
    }
    
    public BigDecimal getTotal() {
    	
    	return amount.add(getVatAmount());
    }


}
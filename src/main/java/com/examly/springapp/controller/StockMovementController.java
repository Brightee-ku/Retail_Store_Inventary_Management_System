package com.examly.springapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/stockmovements")
public class StockMovementController {
    @GetMapping("/{id}")
    public ResponseEntity<String> getStockMovement(@PathVariable Long id){
        return ResponseEntity.ok("Stock moviement with id: "+id);
    }
    
}

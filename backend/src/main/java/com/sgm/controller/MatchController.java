package com.sgm.controller;

import com.sgm.dto.MatchResultDTO;
import com.sgm.service.MatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matches")
@CrossOrigin(origins = "*")
public class MatchController {
    
    @Autowired
    private MatchingService matchingService;
    
    /**
     * Find study group matches for a specific student
     */
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<MatchResultDTO>> findMatches(@PathVariable Long studentId) {
        List<MatchResultDTO> matches = matchingService.findMatches(studentId);
        return ResponseEntity.ok(matches);
    }
}

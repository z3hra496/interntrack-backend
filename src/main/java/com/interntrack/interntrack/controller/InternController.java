package com.interntrack.interntrack.controller;

import com.interntrack.interntrack.entity.Intern;
import com.interntrack.interntrack.service.InternService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/interns")
@CrossOrigin(origins = "*")
public class InternController {

    private final InternService internService;

    public InternController(InternService internService) {
        this.internService = internService;
    }

    @PostMapping
    public Intern saveIntern(@RequestBody Intern intern) {
        return internService.saveIntern(intern);
    }

    @GetMapping
    public List<Intern> getAllInterns() {
        return internService.getAllInterns();
    }

    @DeleteMapping("/{id}")
    public void deleteIntern(@PathVariable Long id) {
        internService.deleteIntern(id);
    }

    @PutMapping("/{id}")
    public Intern updateIntern(@PathVariable Long id,
                               @RequestBody Intern intern) {
        return internService.updateIntern(id, intern);
    }

    @GetMapping("/{id}")
    public Intern getInternById(@PathVariable Long id) {
        return internService.getInternById(id);
    }

    @PutMapping("/{id}/status")
    public Intern updateStatus(@PathVariable Long id,
                               @RequestParam String status) {

        return internService.updateStatus(id, status);
    }
}
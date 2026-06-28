package com.hms_backend.hms_backend.controller;

import com.hospital.hms.entity.Bed;
import com.hospital.hms.repository.BedRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/beds")
public class BedController {

    private final BedRepository repo;
    public BedController(BedRepository repo) { this.repo = repo; }

    @GetMapping               public List<Bed> getAll()                   { return repo.findAll(); }
    @GetMapping("/available") public List<Bed> available()                { return repo.findByStatus("Available"); }
    @PostMapping              public Bed       create(@RequestBody Bed b)  { return repo.save(b); }
}
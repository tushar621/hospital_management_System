package com.hospital_management.controller;

import com.hospital_management.dto.DoctorRequest;
import com.hospital_management.dto.DoctorResponse;
import com.hospital_management.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<DoctorResponse> create(@Valid @RequestBody DoctorRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping
    public List<DoctorResponse> getAll(@RequestParam(required = false) String specialization,
                                       @RequestParam(defaultValue = "false") boolean onlyAvailable) {
        return service.getAll(specialization, onlyAvailable);
    }

    @GetMapping("/{id}")
    public DoctorResponse getById(@PathVariable Long id) { return service.getById(id); }

    @PutMapping("/{id}")
    public DoctorResponse update(@PathVariable Long id, @Valid @RequestBody DoctorRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

package com.hospital_management.controller;

import com.hospital_management.dto.AppointmentRequest;
import com.hospital_management.dto.AppointmentResponse;
import com.hospital_management.entity.AppointmentStatus;
import com.hospital_management.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<AppointmentResponse> book(@Valid @RequestBody AppointmentRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.book(req));
    }

    @GetMapping
    public List<AppointmentResponse> getAll(@RequestParam(required = false) AppointmentStatus status) {
        return service.getAll(status);
    }

    @GetMapping("/{id}")
    public AppointmentResponse getById(@PathVariable Long id) { return service.getById(id); }

    @GetMapping("/patient/{patientId}")
    public List<AppointmentResponse> byPatient(@PathVariable Long patientId) { return service.getByPatient(patientId); }

    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentResponse> byDoctor(@PathVariable Long doctorId) { return service.getByDoctor(doctorId); }

    @PutMapping("/{id}")
    public AppointmentResponse reschedule(@PathVariable Long id, @Valid @RequestBody AppointmentRequest req) {
        return service.reschedule(id, req);
    }

    @PatchMapping("/{id}/cancel")
    public AppointmentResponse cancel(@PathVariable Long id) { return service.cancel(id); }

    @PatchMapping("/{id}/complete")
    public AppointmentResponse complete(@PathVariable Long id) { return service.complete(id); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

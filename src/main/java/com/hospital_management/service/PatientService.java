package com.hospital_management.service;

import com.hospital_management.dto.PatientRequest;
import com.hospital_management.dto.PatientResponse;
import com.hospital_management.entity.Patient;
import com.hospital_management.exception.DuplicateResourceException;
import com.hospital_management.exception.ResourceNotFoundException;
import com.hospital_management.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
@Transactional
public class PatientService {

    private final PatientRepository repo;

    public PatientService(PatientRepository repo) { this.repo = repo; }

    public PatientResponse create(PatientRequest req) {
        if (repo.existsByEmail(req.email()))
            throw new DuplicateResourceException("Patient already exists with email " + req.email());
        Patient p = new Patient();
        apply(p, req);
        return toResponse(repo.save(p));
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> getAll(String search) {
        List<Patient> list = (search == null || search.isBlank())
                ? repo.findAll()
                : repo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(search, search);
        return list.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PatientResponse getById(Long id) { return toResponse(find(id)); }

    public PatientResponse update(Long id, PatientRequest req) {
        Patient p = find(id);
        if (repo.existsByEmailAndIdNot(req.email(), id))
            throw new DuplicateResourceException("Another patient already uses email " + req.email());
        apply(p, req);
        return toResponse(repo.save(p));
    }

    public void delete(Long id) {
        repo.delete(find(id));
    }

    public Patient find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient", id));
    }

    private void apply(Patient p, PatientRequest r) {
        p.setFirstName(r.firstName());
        p.setLastName(r.lastName());
        p.setGender(r.gender());
        p.setDateOfBirth(r.dateOfBirth());
        p.setPhone(r.phone());
        p.setEmail(r.email());
        p.setAddress(r.address());
        p.setBloodGroup(r.bloodGroup());
    }

    private PatientResponse toResponse(Patient p) {
        return new PatientResponse(p.getId(), p.getFirstName(), p.getLastName(), p.getGender(),
                p.getDateOfBirth(), Period.between(p.getDateOfBirth(), LocalDate.now()).getYears(),
                p.getPhone(), p.getEmail(), p.getAddress(), p.getBloodGroup(), p.getCreatedAt());
    }
}

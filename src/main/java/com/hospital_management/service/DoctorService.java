package com.hospital_management.service;

import com.hospital_management.dto.DoctorRequest;
import com.hospital_management.dto.DoctorResponse;
import com.hospital_management.entity.Doctor;
import com.hospital_management.exception.DuplicateResourceException;
import com.hospital_management.exception.ResourceNotFoundException;
import com.hospital_management.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DoctorService {

    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo) { this.repo = repo; }

    public DoctorResponse create(DoctorRequest req) {
        if (repo.existsByEmail(req.email()))
            throw new DuplicateResourceException("Doctor already exists with email " + req.email());
        Doctor d = new Doctor();
        apply(d, req);
        return toResponse(repo.save(d));
    }

    @Transactional(readOnly = true)
    public List<DoctorResponse> getAll(String specialization, boolean onlyAvailable) {
        List<Doctor> list;
        if (specialization != null && !specialization.isBlank()) list = repo.findBySpecializationIgnoreCase(specialization);
        else if (onlyAvailable) list = repo.findByAvailableTrue();
        else list = repo.findAll();
        return list.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public DoctorResponse getById(Long id) { return toResponse(find(id)); }

    public DoctorResponse update(Long id, DoctorRequest req) {
        Doctor d = find(id);
        if (repo.existsByEmailAndIdNot(req.email(), id))
            throw new DuplicateResourceException("Another doctor already uses email " + req.email());
        apply(d, req);
        return toResponse(repo.save(d));
    }

    public void delete(Long id) { repo.delete(find(id)); }

    public Doctor find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor", id));
    }

    private void apply(Doctor d, DoctorRequest r) {
        d.setName(r.name());
        d.setSpecialization(r.specialization());
        d.setPhone(r.phone());
        d.setEmail(r.email());
        d.setConsultationFee(r.consultationFee());
        d.setAvailable(r.available() == null || r.available());
    }

    private DoctorResponse toResponse(Doctor d) {
        return new DoctorResponse(d.getId(), d.getName(), d.getSpecialization(), d.getPhone(),
                d.getEmail(), d.getConsultationFee(), d.isAvailable());
    }
}

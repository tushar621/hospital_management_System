package com.hospital_management.service;

import com.hospital_management.dto.AppointmentRequest;
import com.hospital_management.dto.AppointmentResponse;
import com.hospital_management.entity.*;
import com.hospital_management.exception.BadRequestException;
import com.hospital_management.exception.DuplicateResourceException;
import com.hospital_management.exception.ResourceNotFoundException;
import com.hospital_management.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AppointmentService {

    private final AppointmentRepository repo;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentService(AppointmentRepository repo, PatientService patientService, DoctorService doctorService) {
        this.repo = repo;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    public AppointmentResponse book(AppointmentRequest req) {
        Patient patient = patientService.find(req.patientId());
        Doctor doctor = doctorService.find(req.doctorId());

        if (!doctor.isAvailable())
            throw new BadRequestException(doctor.getName() + " is currently not available");
        checkSlot(doctor.getId(), req.appointmentDateTime());

        Appointment a = new Appointment();
        a.setPatient(patient);
        a.setDoctor(doctor);
        a.setAppointmentDateTime(req.appointmentDateTime());
        a.setReason(req.reason());
        a.setNotes(req.notes());
        a.setStatus(AppointmentStatus.SCHEDULED);
        return toResponse(repo.save(a));
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> getAll(AppointmentStatus status) {
        List<Appointment> list = status == null ? repo.findAll() : repo.findByStatus(status);
        return list.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public AppointmentResponse getById(Long id) { return toResponse(find(id)); }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> getByPatient(Long patientId) {
        patientService.find(patientId);
        return repo.findByPatientId(patientId).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> getByDoctor(Long doctorId) {
        doctorService.find(doctorId);
        return repo.findByDoctorId(doctorId).stream().map(this::toResponse).toList();
    }

    public AppointmentResponse reschedule(Long id, AppointmentRequest req) {
        Appointment a = find(id);
        if (a.getStatus() != AppointmentStatus.SCHEDULED)
            throw new BadRequestException("Only SCHEDULED appointments can be rescheduled");
        boolean slotChanged = !a.getDoctor().getId().equals(req.doctorId())
                || !a.getAppointmentDateTime().equals(req.appointmentDateTime());
        Doctor doctor = doctorService.find(req.doctorId());
        if (slotChanged) {
            if (!doctor.isAvailable())
                throw new BadRequestException(doctor.getName() + " is currently not available");
            checkSlot(doctor.getId(), req.appointmentDateTime());
        }
        a.setDoctor(doctor);
        a.setPatient(patientService.find(req.patientId()));
        a.setAppointmentDateTime(req.appointmentDateTime());
        a.setReason(req.reason());
        a.setNotes(req.notes());
        return toResponse(repo.save(a));
    }

    public AppointmentResponse cancel(Long id) { return changeStatus(id, AppointmentStatus.CANCELLED); }

    public AppointmentResponse complete(Long id) { return changeStatus(id, AppointmentStatus.COMPLETED); }

    public void delete(Long id) { repo.delete(find(id)); }

    private AppointmentResponse changeStatus(Long id, AppointmentStatus target) {
        Appointment a = find(id);
        if (a.getStatus() != AppointmentStatus.SCHEDULED)
            throw new BadRequestException("Appointment is already " + a.getStatus());
        a.setStatus(target);
        return toResponse(repo.save(a));
    }

    private void checkSlot(Long doctorId, LocalDateTime time) {
        if (repo.existsByDoctorIdAndAppointmentDateTimeAndStatus(doctorId, time, AppointmentStatus.SCHEDULED))
            throw new DuplicateResourceException("Doctor already has an appointment at " + time);
    }

    private Appointment find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment", id));
    }

    private AppointmentResponse toResponse(Appointment a) {
        Patient p = a.getPatient();
        Doctor d = a.getDoctor();
        return new AppointmentResponse(a.getId(), p.getId(), p.getFirstName() + " " + p.getLastName(),
                d.getId(), d.getName(), d.getSpecialization(), a.getAppointmentDateTime(),
                a.getStatus(), a.getReason(), a.getNotes());
    }
}

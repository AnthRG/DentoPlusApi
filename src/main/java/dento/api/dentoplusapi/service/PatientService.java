package dento.api.dentoplusapi.service;

import dento.api.dentoplusapi.entity.Audit_log;
import dento.api.dentoplusapi.entity.Patient;
import dento.api.dentoplusapi.repo.AppointmentRepo;
import dento.api.dentoplusapi.repo.AuditLogRepo;
import dento.api.dentoplusapi.repo.PatientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    PatientRepo patientRepo;

    @Autowired
    AppointmentRepo appointmentRepo;

    @Autowired
    AuditLogRepo log;

    public Patient createPatient(Patient patient) {
        patient.setCreatedAt(new Date());
        Audit_log l = new Audit_log();
        l.setAction("Creación de paciente "+patient.getFirstName());
        l.setEntity("Patient");
        l.setEntity_id(patient.getId());
        l.setCreated(new Date());
        log.save(l);
        return patientRepo.save(patient);
    }

    public Boolean validatePatient(Patient p) {
        if (p.getFirstName() == null || p.getFirstName().isEmpty()) return false;
        if (p.getLastName() == null || p.getLastName().isEmpty()) return false;
        if (p.getEmail() == null || p.getEmail().isEmpty()) return false;
        if (p.getPhone() == null || p.getPhone().isEmpty()) return false;
        if (p.getAseguradora() == null || p.getAseguradora().getNombre().isEmpty()) return false;
        if (p.getNumeroSeguro() == null || p.getNumeroSeguro().isEmpty()) return false;
        if (p.getCedula() == null || p.getCedula().isEmpty()) return false;
        return !patientRepo.existsByNumeroSeguroOrCedulaOrPhone(p.getNumeroSeguro(), p.getCedula(), p.getPhone());
    }

    public Patient updatePatient(Patient patient) {
        Audit_log l = new Audit_log();
        l.setAction("Update de paciente " +patient.getFirstName());
        l.setEntity("Patient");
        l.setEntity_id(patient.getId());
        l.setCreated(new Date());
        log.save(l);
        return patientRepo.save(patient);
    }

    public String deletePatient(Patient patient) {
        Audit_log l = new Audit_log();
        l.setCreated(new Date());
        l.setEntity_id(patient.getId());
        l.setEntity("Patient");

        if(appointmentRepo.existsByPatient(patient.getId())) {
            return "No se puede eliminar el paciente "+patient.getFirstName()+" porque tiene citas asociadas.";
        }
        patientRepo.delete(patient);
        l.setAction("Eliminacion del paciente " +patient.getFirstName());
        log.save(l);
        return "Paciente"+patient.getFirstName()+" eliminado correctamente.";
    }

    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    public Patient findPatientById(Long id) {
        return patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }



}

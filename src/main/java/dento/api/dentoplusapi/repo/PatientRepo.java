package dento.api.dentoplusapi.repo;

import dento.api.dentoplusapi.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PatientRepo extends JpaRepository<Patient, Long>, JpaSpecificationExecutor<Patient> {
    boolean existsByNumeroSeguroOrCedula(String numeroSeguro, String cedula);

    boolean existsByNumeroSeguroOrCedulaOrPhone(String numeroSeguro, String cedula, String phone);

    Patient findByNumeroSeguro(String numeroSeguro);
}

package dento.api.dentoplusapi.repo;

import dento.api.dentoplusapi.entidades.Clinical_record;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ClinicalRecordRepo extends JpaRepository<Clinical_record, Long>, JpaSpecificationExecutor<Clinical_record> {
}

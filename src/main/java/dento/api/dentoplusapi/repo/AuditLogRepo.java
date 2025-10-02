package dento.api.dentoplusapi.repo;

import dento.api.dentoplusapi.entidades.Audit_log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AuditLogRepo extends JpaRepository<Audit_log, Long>, JpaSpecificationExecutor<Audit_log> {
}

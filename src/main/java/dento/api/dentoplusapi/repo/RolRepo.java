package dento.api.dentoplusapi.repo;

import dento.api.dentoplusapi.entidades.Rol;
import dento.api.dentoplusapi.entidades.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RolRepo extends JpaRepository<Rol, Long>, JpaSpecificationExecutor<Rol> {
}

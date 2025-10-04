package dento.api.dentoplusapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Seguro {
    @Id
    private Long id;
    private String nombre;
    private String reglas;
    private String email;
    private String phone;
}

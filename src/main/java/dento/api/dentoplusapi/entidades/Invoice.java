package dento.api.dentoplusapi.entidades;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Patient patient;
    private float total;
    private float paid_amount;
    private String status; //pending, paid, partial, cancelled
    private String description;
}

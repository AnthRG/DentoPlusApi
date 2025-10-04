package dento.api.dentoplusapi.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private Date birthDate;
    private String phone;
    private String email;
    private String address;
    private Date createdAt;
    private String cedula;
    private String numeroSeguro;
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Seguro Aseguradora;
}

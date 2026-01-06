package ec.edu.taller.petroserv.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "empresa_operadora")
public class EmpresaOperadora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String razonSocial;

    @Column(nullable = false, length = 20, unique = true)
    private String ruc;

    @Column(nullable = false, length = 80)
    private String ciudad;

    // Relación 1..N: una empresa puede tener varias personas registradas.
    // Se deja ignorado en JSON para evitar ciclos al exponer la API.
    @JsonIgnore
    @OneToMany(mappedBy = "empresaOperadora", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Persona> personas = new ArrayList<>();

    protected EmpresaOperadora() {
    }

    public EmpresaOperadora(String razonSocial, String ruc, String ciudad) {
        this.razonSocial = razonSocial;
        this.ruc = ruc;
        this.ciudad = ciudad;
    }

    public Long getId() { return id; }
    public String getRazonSocial() { return razonSocial; }
    public String getRuc() { return ruc; }
    public String getCiudad() { return ciudad; }
    public List<Persona> getPersonas() { return personas; }

    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public void setRuc(String ruc) { this.ruc = ruc; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setPersonas(List<Persona> personas) { this.personas = personas; }
}


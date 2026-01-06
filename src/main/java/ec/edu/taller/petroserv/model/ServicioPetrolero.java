package ec.edu.taller.petroserv.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "servicio_petrolero")
public class ServicioPetrolero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 90)
    private String nombre;

    @Column(nullable = false, length = 180)
    private String descripcion;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal tarifaBaseUsd;

    // Relación 1..N: un servicio puede estar en varias solicitudes.
    @JsonIgnore
    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<SolicitudServicio> solicitudes = new ArrayList<>();

    protected ServicioPetrolero() {
    }

    public ServicioPetrolero(String nombre, String descripcion, BigDecimal tarifaBaseUsd) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tarifaBaseUsd = tarifaBaseUsd;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getTarifaBaseUsd() { return tarifaBaseUsd; }
    public List<SolicitudServicio> getSolicitudes() { return solicitudes; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setTarifaBaseUsd(BigDecimal tarifaBaseUsd) { this.tarifaBaseUsd = tarifaBaseUsd; }
    public void setSolicitudes(List<SolicitudServicio> solicitudes) { this.solicitudes = solicitudes; }
}


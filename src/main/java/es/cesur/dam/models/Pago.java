package es.cesur.dam.models;

import java.time.LocalDate;

public class Pago {
    private Long id;
    private LocalDate fecha;
    private String concepto;
    private Long importe;
    private Long socio_id;

    public Pago(Long id, LocalDate fecha, String concepto, Long importe, Long socio_id) {
        this.id = id;
        this.fecha = fecha;
        this.concepto = concepto;
        this.importe = importe;
        this.socio_id = socio_id;
    }

    public Long getSocio_id() {
        return socio_id;
    }

    public void setSocio_id(Long socio_id) {
        this.socio_id = socio_id;
    }

    public Long getImporte() {
        return importe;
    }

    public void setImporte(Long importe) {
        this.importe = importe;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
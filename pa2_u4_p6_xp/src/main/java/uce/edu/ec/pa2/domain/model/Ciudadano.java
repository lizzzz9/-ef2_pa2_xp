package uce.edu.ec.pa2.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name ="ciudadano")
public class Ciudadano {
    @Id
    @SequenceGenerator(name ="seq_cedula")
    @Column(name = "ciu_cedula")
    private String cedula;
    @Column(name="ciu_nombre")
    private String nombre ;
    @Column(name = "ciu_apellido")
    private String apellido;
    @Column(name = "ciu_genero")
    private String genero;
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }


    


}

package uce.edu.ec.pa2.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
@NamedQueries({
    @NamedQuery(name="Vehiculo.porPlaca",query="SELECT v FROM Vehiculo v WHERE v.placa=:placa")
})

public class Vehiculo extends PanacheEntityBase{

    @Id
    @SequenceGenerator(name = "seq_vehiculo_generator", sequenceName = "seq_generator", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_vehiculo_generator")
    @Column(name = "vehi_id")
    private Integer id;
    @Column(name = "vehi_placa")
    private String placa;
    @Column (name ="vehi_marca")
    private String marca;
    @Column(name = "vehi_modelo")
    private String modelo;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    

}

package uce.edu.ec.pa2.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa2.application.interceptor.Auditar;
import uce.edu.ec.pa2.domain.model.Vehiculo;
import uce.edu.ec.pa2.infraestructure.repository.VehiculoRepositoryImpl;

@Transactional
@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepositoryImpl vehiculoRepository;
    @Auditar
    public Vehiculo buscarPorId(Integer id) {
        return this.vehiculoRepository.findById(id);
    }


    @Auditar
    public void insertar(Vehiculo vehiculo) {

        this.vehiculoRepository.persist(vehiculo);
    }
    @Auditar
    public void borrarPorId(Vehiculo vehiculo, Integer id) {
        Vehiculo vehiculoBorrado = this.vehiculoRepository.findById(id);
        this.vehiculoRepository.delete(vehiculoBorrado);

    }
    @Auditar
    public void actualizar(Vehiculo vehiculoActualizado, String placa) {
        Vehiculo vehiculoBase = this.vehiculoRepository.buscarPorPlaca(placa);
        vehiculoBase.setPlaca(vehiculoActualizado.getPlaca());
        vehiculoBase.setModelo(vehiculoActualizado.getMarca());
        vehiculoBase.setModelo(vehiculoActualizado.getModelo());

    }

}

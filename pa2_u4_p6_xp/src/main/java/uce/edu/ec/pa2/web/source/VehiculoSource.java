package uce.edu.ec.pa2.web.source;

import org.hibernate.service.spi.InjectService;

import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.pa2.application.service.VehiculoService;
import uce.edu.ec.pa2.domain.model.Vehiculo;
import uce.edu.ec.pa2.infraestructure.repository.VehiculoRepositoryImpl;

@Path("/Vehiculo")
public class VehiculoSource {

    @Inject
    private VehiculoService vehiculoService;

    @Inject
    private VehiculoRepositoryImpl vehiculoRepository;

    @Path("/PorId/{id1}")
    private Vehiculo buscarPorId(Integer id ){
        return this.vehiculoService.buscarPorId(id);

    }

    @Path("/porPlaca")
    public Vehiculo buscarPorPlaca(String placa){
        return this.vehiculoRepository.buscarPorPlaca(placa);
    }

    @Path("/insertar")
    public void insertar(Vehiculo vehiculo){
        this.vehiculoService.insertar(vehiculo);
    }

    @Path("/borrarPorId")
    public void borrarPorId(Vehiculo vehiculo,Integer id){
        this.vehiculoService.borrarPorId(vehiculo, id );
    }

    @Path("/actualizar")
    public void actualizar(Vehiculo vehiculo,String placa){
        this.vehiculoService.actualizar(vehiculo, placa);

    }

}

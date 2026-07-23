package uce.edu.ec.pa2;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.ec.pa2.application.service.VehiculoService;
import uce.edu.ec.pa2.domain.model.Vehiculo;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class,args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private VehiculoService vehiculoService;
        @Override
        public int run(String... args) throws Exception {
            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setPlaca("PCT9585");
            vehiculo.setModelo("Chevrolet");
            vehiculo.setMarca("");

            this.vehiculoService.insertar(vehiculo);
            return 0;
        }
    
        
    }

}

package org.example.back2;

import org.example.back2.model.Cine;
import org.example.back2.model.CineDetalle;
import org.example.back2.model.Sala;
import org.example.back2.service.CineService;
import org.example.back2.service.CineDetalleService;
import org.example.back2.service.SalaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Back2Application {
    public static void main(String[] args) {
        SpringApplication.run(Back2Application.class, args);
    }

    // Se ejecuta automáticamente al iniciar la app
    @Bean
    public CommandLineRunner runner(CineService cineService,
                                    CineDetalleService detalleService,
                                    SalaService salaService) {
        return args -> {
            // Crear cine
            Cine c = new Cine();
            c.setNombre("Cine Prueba");
            c.setDireccion("Calle 123");
            c.setTelefono("3000000000");

            // Detalle
            CineDetalle det = new CineDetalle();
            det.setHistoria("Historia del cine prueba");
            det.setMision("Misión prueba");
            det.setVision("Visión prueba");
            c.setDetalle(det); // relación OneToOne

            // Sala
            Sala s1 = new Sala();
            s1.setNombre("Sala 1");
            s1.setCapacidad(120);
            c.addSala(s1); // relación OneToMany

            // Guardar cine (cascade guarda detalle y salas)
            cineService.guardar(c);

            // Confirmación en consola
            System.out.println("✅ Cine de prueba guardado: " + c.getNombre());
        };
    }
}

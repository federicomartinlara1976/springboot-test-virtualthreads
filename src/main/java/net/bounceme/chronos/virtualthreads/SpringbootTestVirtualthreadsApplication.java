package net.bounceme.chronos.virtualthreads;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class SpringbootTestVirtualthreadsApplication implements CommandLineRunner  {

	public static void main(String[] args) {
		SpringApplicationBuilder builder = new SpringApplicationBuilder(SpringbootTestVirtualthreadsApplication.class);
		builder.headless(false);
		builder.run(args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		String version = System.getProperty("java.version");
		log.info("Java version: {}", version);
		
		// Ejemplo 1: Crear un virtual thread directamente
        Helper.crearVirtualThreadIndividual();

        // Ejemplo 2: Usar ExecutorService con virtual threads (recomendado)
        Helper.probarExecutorConVirtualThreads();

        // Ejemplo 3: Comparación con platform threads
        Helper.compararRendimiento();
	}

}

package net.bounceme.chronos.virtualthreads.config;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync  // Habilita la ejecución asíncrona
public class VirtualThreadConfig {

	@Bean(name = "virtualThreadExecutor")
    public Executor virtualThreadExecutor() {
        // Crea un Executor que usa Virtual Threads
        return Executors.newVirtualThreadPerTaskExecutor();
    }
}

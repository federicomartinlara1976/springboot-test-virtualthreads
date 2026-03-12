package net.bounceme.chronos.virtualthreads.config;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VirtualThreadPoolConfig {

	@Bean(destroyMethod = "close")  // Cierra el executor al finalizar la aplicación
    public ExecutorService virtualThreadPool() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }
}

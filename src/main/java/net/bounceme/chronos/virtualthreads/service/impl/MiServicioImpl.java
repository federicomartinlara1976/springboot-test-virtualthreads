package net.bounceme.chronos.virtualthreads.service.impl;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.virtualthreads.service.MiServicio;

@Service
@Slf4j
public class MiServicioImpl implements MiServicio {
	
	@Override
	@Async("virtualThreadExecutor")  // Usa el executor de Virtual Threads
    public CompletableFuture<String> procesarTareaLenta() throws InterruptedException {
        log.info("🔹 Ejecutando en {}", Thread.currentThread());
        Thread.sleep(2000); // Simula una operación bloqueante (ej: llamada a API externa)
        return CompletableFuture.completedFuture("Tarea completada en " + Thread.currentThread());
    }
}

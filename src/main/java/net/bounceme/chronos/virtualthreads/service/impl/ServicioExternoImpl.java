package net.bounceme.chronos.virtualthreads.service.impl;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import net.bounceme.chronos.virtualthreads.service.ServicioExterno;

@Service
public class ServicioExternoImpl implements ServicioExterno {

	@Override
	@Async("virtualThreadExecutor")
	public CompletableFuture<String> llamarServicioA() throws InterruptedException {
		// Simular llamada HTTP bloqueante
		Thread.sleep(1000);
		return CompletableFuture.completedFuture("Respuesta del Servicio A (en " + Thread.currentThread() + ")");
	}

	@Override
	@Async("virtualThreadExecutor")
	public CompletableFuture<String> llamarServicioB() throws InterruptedException {
		Thread.sleep(1500);
		return CompletableFuture.completedFuture("Respuesta del Servicio B (en " + Thread.currentThread() + ")");
	}
}

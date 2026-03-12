package net.bounceme.chronos.virtualthreads.service;

import java.util.concurrent.CompletableFuture;

public interface ServicioExterno {

	CompletableFuture<String> llamarServicioA() throws InterruptedException;

	CompletableFuture<String> llamarServicioB() throws InterruptedException;

}
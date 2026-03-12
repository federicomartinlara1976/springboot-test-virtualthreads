package net.bounceme.chronos.virtualthreads.service;

import java.util.concurrent.CompletableFuture;

public interface MiServicio {

	CompletableFuture<String> procesarTareaLenta() throws InterruptedException;

}
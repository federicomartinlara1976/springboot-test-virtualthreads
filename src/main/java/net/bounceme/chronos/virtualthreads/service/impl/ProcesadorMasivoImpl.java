package net.bounceme.chronos.virtualthreads.service.impl;

import java.util.List;
import java.util.concurrent.ExecutorService;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.virtualthreads.service.ProcesadorMasivo;

@Service
@Slf4j
public class ProcesadorMasivoImpl implements ProcesadorMasivo {

	private ExecutorService virtualThreadPool;
	
    public ProcesadorMasivoImpl(ExecutorService virtualThreadPool) {
		this.virtualThreadPool = virtualThreadPool;
	}

	@Override
	public void procesarListado(List<String> items) {
        items.forEach(item -> 
            virtualThreadPool.submit(() -> {
                log.info("Procesando {} en {}", item, Thread.currentThread());
                
                // Simular operación bloqueante (ej: guardar en BD)
                try {
                	Thread.sleep(5000);
                } catch (InterruptedException e) {
                	Thread.currentThread().interrupt();
                }
            }));
    }
}

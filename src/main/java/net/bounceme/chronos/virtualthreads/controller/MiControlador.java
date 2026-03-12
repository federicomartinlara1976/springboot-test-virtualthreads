package net.bounceme.chronos.virtualthreads.controller;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.virtualthreads.service.MiServicio;
import net.bounceme.chronos.virtualthreads.service.ProcesadorMasivo;
import net.bounceme.chronos.virtualthreads.service.ServicioExterno;

@RestController
@Slf4j
public class MiControlador {

	private MiServicio miServicio;
	
	private ProcesadorMasivo procesadorMasivo;
	
	private ServicioExterno servicioExterno;
	
    public MiControlador(MiServicio miServicio, 
    		ProcesadorMasivo procesadorMasivo, ServicioExterno servicioExterno) {
		this.miServicio = miServicio;
		this.procesadorMasivo = procesadorMasivo;
		this.servicioExterno = servicioExterno;
	}

	@GetMapping("/procesar")
    @SneakyThrows
    public CompletableFuture<String> procesar() {
        log.info("📥 Petición recibida en {}", Thread.currentThread());
        return miServicio.procesarTareaLenta();
    }
	
	@PostMapping("/procesar-lote")
    public String procesarLote(@RequestBody List<String> items) {
        procesadorMasivo.procesarListado(items);
        return "Procesando " + items.size() + " items en segundo plano";
    }
	
	@GetMapping("/combinar")
    public String combinarRespuestas() throws ExecutionException, InterruptedException {
        long inicio = System.currentTimeMillis();

        // Llamadas en paralelo (cada una en un Virtual Thread)
        CompletableFuture<String> futuroA = servicioExterno.llamarServicioA();
        CompletableFuture<String> futuroB = servicioExterno.llamarServicioB();

        // Esperar resultados (no bloquea el hilo principal gracias a Virtual Threads)
        String respuestaA = futuroA.get();
        String respuestaB = futuroB.get();

        long fin = System.currentTimeMillis();
        return String.format(
            "Resultado combinado:%n- %s%n- %s%nTiempo total: %,d ms",
            respuestaA, respuestaB, fin - inicio
        );
    }
}

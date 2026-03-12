package net.bounceme.chronos.virtualthreads;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

@UtilityClass
@Slf4j
public class Helper {

	/**
	 * Ejemplo 1: Crear un virtual thread de forma directa.
	 */
	public void crearVirtualThreadIndividual() {
		Thread virtualThread = Thread.ofVirtual().name("mi-virtual-thread").start(() -> {
			log.info("✅ Hola desde {}", Thread.currentThread());
			bloquearSimulandoIO(); // Simula una operación bloqueante (ej: consulta a BD)
			log.info("⏳ Terminé la tarea en {}", Thread.currentThread());
		});
		log.info("🔹 Virtual Thread creado: {}", virtualThread);
	}

	/**
	 * Ejemplo 2: Usar ExecutorService con virtual threads (para pools de tareas).
	 * Ideal para servidores con miles de conexiones concurrentes.
	 */
	public void probarExecutorConVirtualThreads() throws InterruptedException {
		// Crear un executor que genera un virtual thread por tarea
		try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
			int numTareas = 10_000; // ¡10K tareas concurrentes sin problemas!
			log.info("🚀 Enviando {} tareas concurrentes...", numTareas);

			long inicio = System.currentTimeMillis();
			IntStream.range(0, numTareas).forEach(i -> 
				executor.submit(() -> {
					bloquearSimulandoIO(); // Cada tarea simula un bloqueo (ej: I/O)
					if (i % 1000 == 0) {
						log.info("✔ Tarea {} completada en {}", i, Thread.currentThread());
					}
				}));
			executor.shutdown();
			executor.awaitTermination(1, TimeUnit.MINUTES);
			long fin = System.currentTimeMillis();
			log.info("⏱ Tiempo total con Virtual Threads: {} ms", fin - inicio);
		} // El executor se cierra automáticamente (try-with-resources)
	}

	/**
	 * Ejemplo 3: Comparación de rendimiento con platform threads.
	 */
	public void compararRendimiento() throws InterruptedException {
		int numTareas = 1000;
		log.info("📊 Comparando {} tareas con Virtual Threads vs Platform Threads...", numTareas);

		// Prueba con Virtual Threads
		long inicioVT = System.currentTimeMillis();
		probarConVirtualThreads(numTareas);
		long finVT = System.currentTimeMillis();
		log.info("⏱ Virtual Threads: {} ms", finVT - inicioVT);

		// Prueba con Platform Threads (thread pool limitado)
		long inicioPT = System.currentTimeMillis();
		probarConPlatformThreads(numTareas);
		long finPT = System.currentTimeMillis();
		log.info("⏱ Platform Threads: {} ms", finPT - inicioPT);
	}

	private void probarConVirtualThreads(int numTareas) throws InterruptedException {
		try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
			IntStream.range(0, numTareas).forEach(i -> 
				executor.submit(() -> bloquearSimulandoIO()));
			executor.shutdown();
			executor.awaitTermination(1, TimeUnit.MINUTES);
		}
	}

	private void probarConPlatformThreads(int numTareas) throws InterruptedException {
		// Thread pool limitado (ej: 200 hilos, típico en servidores tradicionales)
		try (var executor = Executors.newFixedThreadPool(200)) {
			IntStream.range(0, numTareas).forEach(i -> 
				executor.submit(() -> bloquearSimulandoIO()));
			executor.shutdown();
			executor.awaitTermination(1, TimeUnit.MINUTES);
		}
	}

	/**
	 * Simula una operación bloqueante (ej: consulta a BD, llamada HTTP).
	 */
	private void bloquearSimulandoIO() {
		try {
			// Simular latencia de I/O (ej: 100ms)
			Thread.sleep(100);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}

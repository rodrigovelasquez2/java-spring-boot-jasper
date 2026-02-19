package com.rodvels.reports;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de entrada para la aplicación de generación de reportes Jasper.
 * <p>
 * Esta clase inicializa el contexto de Spring Boot, permitiendo el escaneo de componentes,
 * la configuración automática y la ejecución de la aplicación web.
 * </p>
 *
 * @author Rodrigo
 * @version 1.0
 */
@SpringBootApplication
public class ReportApplication {

    /**
     * Punto de entrada principal para la aplicación.
     * <p>
     * Este método utiliza {@link SpringApplication#run(Class, String...)} para lanzar
     * la aplicación Spring Boot, cargando todas las configuraciones definidas.
     * </p>
     *
     * @param args Argumentos de la línea de comandos pasados a la aplicación al iniciar.
     */
	public static void main(String[] args) {
		SpringApplication.run(ReportApplication.class, args);
	}

}

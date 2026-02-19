package com.rodvels.reports.controller;

import com.rodvels.reports.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para la gestión de solicitudes de generación de reportes.
 * <p>
 * Esta clase expone los endpoints necesarios para que los clientes puedan
 * solicitar la generación de documentos en formato PDF a partir de plantillas Jasper.
 * Utiliza {@link ReportService} para realizar el procesamiento técnico del reporte.
 * </p>
 *
 * @author Rodrigo
 * @version 1.0
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReportController {
    /**
     * Servicio encargado de la lógica de negocio para la generación de reportes.
     */
    private final ReportService  reportService;

    /**
     * Endpoint para generar y obtener un reporte en formato PDF.
     * <p>
     * Este método procesa una solicitud GET para el recurso "/api/report".
     * Llama al servicio de reportes para generar un archivo PDF basado en la plantilla "mi_reporte".
     * </p>
     *
     * @return Una respuesta {@link ResponseEntity} que contiene:
     *         <ul>
     *           <li>El arreglo de bytes del PDF generado en el cuerpo.</li>
     *           <li>Cabeceras HTTP configuradas para visualización "inline" en el navegador.</li>
     *           <li>Estado HTTP 200 (OK) en caso de éxito.</li>
     *           <li>Estado HTTP 500 (Internal Server Error) si ocurre un fallo durante la generación.</li>
     *         </ul>
     */
    @GetMapping("/report")
    public ResponseEntity<byte []> generateReport(){
        try {
            byte [] reportBytes = reportService.generateReport("mi_reporte");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.add("Content-Disposition", "inline; filename=report.pdf");
            return new ResponseEntity<>(reportBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }


}

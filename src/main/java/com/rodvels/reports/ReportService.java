package com.rodvels.reports;

import net.sf.jasperreports.engine.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Map;

/**
 * Servicio encargado de la generación técnica de reportes Jasper.
 * <p>
 * Esta clase se encarga de:
 * <ul>
 *   <li>Cargar los archivos de plantilla (.jasper) desde el classpath.</li>
 *   <li>Rellenar los reportes con parámetros y fuentes de datos (o una fuente vacía).</li>
 *   <li>Exportar los reportes rellenos a formato PDF en formato de arreglo de bytes.</li>
 * </ul>
 * </p>
 *
 * @author Rodrigo
 * @version 1.0
 */
@Service
public class ReportService {

    /**
     * Genera un reporte en formato PDF a partir de una plantilla pre-compilada.
     * <p>
     * Este método recibe el nombre base de la plantilla, la localiza en la carpeta
     * "/reports/", rellena el reporte sin parámetros externos y con un origen de datos vacío.
     * Finalmente, exporta el resultado directamente a un flujo de bytes PDF.
     * </p>
     *
     * @param reportName Nombre del archivo de reporte sin extensión (ej: "mi_reporte").
     * @return Un arreglo de bytes ({@code byte[]}) que representa el documento PDF generado.
     * @throws JRException Si ocurre un error durante la carga de la plantilla, el relleno o la exportación del reporte.
     */
    public byte [] generateReport(String reportName) throws JRException {
        Map<String, Object> params = null;

        // Localiza el recurso de la plantilla en el classpath dentro de src/main/resources/reports/
        InputStream reportStream = this.getClass().getResourceAsStream("/reports/" + reportName + ".jasper");

        // Rellena el reporte Jasper utilizando una fuente de datos vacía (JREmptyDataSource)
        JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, params, new JREmptyDataSource());

        // Exporta el objeto JasperPrint procesado a un arreglo de bytes en formato PDF
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}

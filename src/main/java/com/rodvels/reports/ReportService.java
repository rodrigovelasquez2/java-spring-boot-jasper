package com.rodvels.reports;

import net.sf.jasperreports.engine.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Map;

/*
* Esta clase se encarga de cargar el reporte Jasper desde el classpath, llenarlo con
* datos (en este caso, se utiliza un JREmptyDataSource para reportes sin datos) y exportarlo
* a PDF. El método generateReport recibe el nombre del reporte (sin extensión) y devuelve
* el reporte generado como un arreglo de bytes, que puede ser enviado al cliente para su descarga.
* @author Rodrigo
* @code Asistencia Claude Code
* */
@Service
public class ReportService {
    // Lógica para generar el reporte en formato PDF o Excel
    public byte [] generateReport(String reportName) throws JRException {
        Map<String, Object> params = null;

        // Carga el reporte Jasper desde el classpath
        InputStream reportStream = this.getClass().getResourceAsStream("/reports/" + reportName + ".jasper");
        //
        JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, params, new JREmptyDataSource());

        // Exporta el reporte a PDF y devuelve el resultado como un arreglo de bytes
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}

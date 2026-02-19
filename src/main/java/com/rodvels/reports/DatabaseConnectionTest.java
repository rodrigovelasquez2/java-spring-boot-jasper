package com.rodvels.reports;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
/**
 * Componente de utilidad para probar y validar la conectividad con la base de datos MySQL configurada.
 * <p>
 * Esta clase se ejecuta automáticamente al iniciar la aplicación Spring Boot, siempre que
 * la propiedad {@code app.db-test.enabled} esté establecida en {@code true}.
 * Realiza dos pruebas: una de conexión directa vía JDBC y otra a través de JPA (EntityManager).
 * </p>
 *
 * @author Rodrigo
 * @version 1.0
 */
@ConditionalOnProperty(name = "app.db-test.enabled", havingValue = "true")
@Component
public class DatabaseConnectionTest implements CommandLineRunner {

    /**
     * Fuente de datos inyectada automáticamente según la configuración de {@code application.properties}.
     */
    private final DataSource dataSource;

    /**
     * Contexto de persistencia inyectado por JPA para interactuar con Hibernate.
     */
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Constructor único para la inyección de dependencias necesaria para las pruebas.
     *
     * @param dataSource El objeto {@link DataSource} que proporciona acceso a las conexiones JDBC.
     */
    public DatabaseConnectionTest(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Método ejecutado al inicio de la aplicación para lanzar las pruebas de conectividad.
     *
     * @param args Argumentos recibidos de la línea de comandos al iniciar Spring.
     * @throws Exception Si ocurre algún error inesperado fuera del flujo controlado de las pruebas.
     */
    @Override
    public void run(String... args) throws Exception {
        testDataSourceConnection();
        testJpaConnection();
    }

    /**
     * Prueba la conectividad directa a través de JDBC utilizando el {@code DataSource}.
     * <p>
     * Este método solicita una conexión, recupera metadatos del servidor MySQL
     * y los imprime en consola para confirmar los detalles de la conexión establecida.
     * </p>
     */
    private void testDataSourceConnection() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║     TEST 1: DataSource Connection    ║");
        System.out.println("╚══════════════════════════════════════╝");

        try (Connection connection = dataSource.getConnection()) {

            DatabaseMetaData metaData = connection.getMetaData();

            System.out.println("✅ Conexión JDBC exitosa!");
            System.out.println("   🔹 Base de datos : " + metaData.getDatabaseProductName());
            System.out.println("   🔹 Versión       : " + metaData.getDatabaseProductVersion());
            System.out.println("   🔹 Driver        : " + metaData.getDriverName());
            System.out.println("   🔹 URL           : " + metaData.getURL());
            System.out.println("   🔹 Usuario       : " + metaData.getUserName());
            System.out.println("   🔹 Auto-commit   : " + connection.getAutoCommit());

        } catch (Exception e) {
            System.out.println("❌ Error en conexión DataSource:");
            System.out.println("   Causa: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Prueba la conectividad a través de la capa JPA utilizando el {@code EntityManager}.
     * <p>
     * Ejecuta una consulta nativa simple ({@code SELECT DATABASE()}) para confirmar
     * que Hibernate es capaz de comunicarse correctamente con el motor de base de datos.
     * </p>
     */
    private void testJpaConnection() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║       TEST 2: JPA / Hibernate        ║");
        System.out.println("╚══════════════════════════════════════╝");

        try {
            // Ejecuta una consulta nativa simple para validar JPA
            Object result = entityManager
                    .createNativeQuery("SELECT DATABASE()")
                    .getSingleResult();

            System.out.println("✅ Conexión JPA/Hibernate exitosa!");
            System.out.println("   🔹 Base de datos activa : " + result);
            System.out.println("   🔹 EntityManager        : " + entityManager.getClass().getSimpleName());

            // Verifica que el EntityManager esté abierto
            System.out.println("   🔹 EntityManager abierto: " + entityManager.isOpen());

        } catch (Exception e) {
            System.out.println("❌ Error en conexión JPA:");
            System.out.println("   Causa: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n══════════════════════════════════════════\n");
    }
}
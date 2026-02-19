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
 Clase de prueba para validar la conexión a la base de datos configurada en application.properties.
 @author Rodrigo
 @code Asistencia Claude Code
 */
@ConditionalOnProperty(name = "app.db-test.enabled", havingValue = "true")
@Component
public class DatabaseConnectionTest implements CommandLineRunner {

    // Inyección del DataSource configurado en application.properties
    private final DataSource dataSource;

    // Inyección del EntityManager de JPA/Hibernate
    @PersistenceContext
    private EntityManager entityManager;

    public DatabaseConnectionTest(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {
        testDataSourceConnection();
        testJpaConnection();
    }

    // ─────────────────────────────────────────────
    // Test 1: Conexión directa via DataSource (JDBC)
    // ─────────────────────────────────────────────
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

    // ─────────────────────────────────────────────
    // Test 2: Conexión via JPA / Hibernate
    // ─────────────────────────────────────────────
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
/**
 * File: DbInitRunner.java
 * Location: ecomm_backend.ecomm_backend.db
 * Author: Viral Prajapati
 * Date: 2025-09-04
 *
 * Purpose:
 * ----------
 * - This class is a startup runner that executes Flyway database migrations when the application starts.
 * - It ensures that the database schema is kept in sync with the migration scripts located under resources/db/migration.
 * - Flyway is injected as an optional dependency, so the application does not fail in environments (e.g., tests)
 *   where Flyway is disabled via `spring.flyway.enabled=false`.
 *
 * Behavior:
 * ----------
 * - On application startup, the `run()` method checks if a Flyway bean is present.
 * - If Flyway is available, it triggers `flyway.migrate()` to apply all pending migrations.
 * - If Flyway is disabled, the runner safely skips execution without throwing exceptions.
 */

package ecomm_backend.ecomm_backend.db;

// =============================
// Import Statements
// =============================

import org.flywaydb.core.Flyway; 
// Flyway is a database migration tool that applies versioned SQL scripts to keep the database schema in sync.

import org.springframework.boot.CommandLineRunner; 
// CommandLineRunner is a Spring Boot interface that allows execution of code after the application context is loaded.

import org.springframework.stereotype.Component; 
// Marks this class as a Spring component so that it is detected during component scanning.

import java.util.Optional; 
// Optional is used here to make Flyway injection non-mandatory, preventing failures when Flyway is disabled.


/**
 * Class: DbInitRunner
 * --------------------
 * Executes Flyway migrations on application startup.
 * Uses Optional<Flyway> to gracefully handle environments where Flyway is disabled.
 */
@Component
public class DbInitRunner implements CommandLineRunner {

    // =============================
    // Field Declarations
    // =============================

    private final Optional<Flyway> flyway; 
    // Holds the Flyway instance if available. If Flyway is disabled, this will be empty.

    // =============================
    // Constructor
    // =============================

    /**
     * Constructor for DbInitRunner.
     *
     * @param flyway Optional Flyway instance provided by Spring Boot (empty if Flyway is disabled).
     */
    public DbInitRunner(Optional<Flyway> flyway) {
        this.flyway = flyway;
    }

    // =============================
    // Methods
    // =============================

    /**
     * Method: run
     * ------------
     * Executed after application startup.
     * - If Flyway is present, triggers migration scripts.
     * - If Flyway is disabled, logs a safe skip message.
     *
     * @param args Command-line arguments passed at application startup.
     */
    @Override
    public void run(String... args) {
        // Check if Flyway is present
        flyway.ifPresentOrElse(
            f -> {
                // Run Flyway migrations
                f.migrate();
                System.out.println("✅ Flyway migrations executed successfully.");
            },
            () -> {
                // Skip migrations gracefully
                System.out.println("⚠️ Flyway is disabled. Skipping database migrations.");
            }
        );
    }
}














// /**
//  * File: DataInitializer.java
//  * Location: ecomm_backend.ecomm_backend.startup
//  * Author: Viral Prajapati
//  * Date: 2025-09-02
//  * 
//  * Seeds initial data (roles, admin user, categories) on application startup.
//  */

// package ecomm_backend.ecomm_backend.startup;

// import ecomm_backend.ecomm_backend.entity.role.Role;
// import ecomm_backend.ecomm_backend.repository.user.RoleRepository;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.stereotype.Component;

// @Component
// public class DataInitializer implements CommandLineRunner {

//     private final RoleRepository roleRepository;

//     public DataInitializer(RoleRepository roleRepository) {
//         this.roleRepository = roleRepository;
//     }

//     @Override
//     public void run(String... args) {
//         if (roleRepository.count() == 0) {
//             Role admin = new Role();
//             admin.setName("ROLE_ADMIN");

//             Role customer = new Role();
//             customer.setName("ROLE_CUSTOMER");

//             roleRepository.save(admin);
//             roleRepository.save(customer);

//             System.out.println("✅ Seeded default roles");
//         }
//     }
// }













// package ecomm_backend.ecomm_backend.db;

// import org.flywaydb.core.Flyway;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
// import org.springframework.core.io.ClassPathResource;
// import org.springframework.jdbc.core.JdbcTemplate;
// import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
// import org.springframework.stereotype.Component;

// import javax.sql.DataSource;
// import java.util.Arrays;

// @Component
// @ConditionalOnProperty(name = "spring.flyway.enabled", havingValue = "true", matchIfMissing = true)
// public class DbInitRunner implements CommandLineRunner {

//     private final Flyway flyway;
//     private final DataSource dataSource;
//     private final JdbcTemplate jdbcTemplate;

//     // Flyway metadata table name (default = flyway_schema_history)
//     @Value("${spring.flyway.table:flyway_schema_history}")
//     private String flywayHistoryTable;

//     public DbInitRunner(Flyway flyway, DataSource dataSource) {
//         this.flyway = flyway;
//         this.dataSource = dataSource;
//         this.jdbcTemplate = new JdbcTemplate(dataSource);
//     }

//     @Override
//     public void run(String... args) {
//         // Accept commands like:
//         //   --db=migrate | --db=rollback | --db=repair | --db=clean
//         // or plain: migrate / rollback / repair / clean
//         String cmd = Arrays.stream(args)
//                 .filter(a -> a.startsWith("db=") ||
//                              a.equalsIgnoreCase("migrate") ||
//                              a.equalsIgnoreCase("rollback") ||
//                              a.equalsIgnoreCase("repair") ||
//                              a.equalsIgnoreCase("clean"))
//                 .findFirst()
//                 .orElse(null);

//         if (cmd == null) return; // do nothing if no db command was passed

//         if (cmd.startsWith("db=")) cmd = cmd.substring(3);

//         switch (cmd.toLowerCase()) {
//             case "migrate":
//                 System.out.println("▶ Flyway migrate");
//                 flyway.migrate();
//                 break;

//             case "repair":
//                 System.out.println("▶ Flyway repair");
//                 flyway.repair();
//                 break;

//             case "clean":
//                 System.out.println("▶ Flyway clean");
//                 flyway.clean();
//                 break;

//             case "rollback":
//                 System.out.println("▶ Manual rollback (Flyway Community)");
//                 rollbackLastMigration();
//                 break;

//             default:
//                 System.out.println("Unknown db command. Use: db=migrate | db=rollback | db=repair | db=clean");
//         }
//     }

//     /**
//      * Rolls back the last successful migration by:
//      *  1) Reading last applied version from flyway_schema_history
//      *  2) Executing matching classpath script: db/rollback/V<version>__rollback.sql
//      *  3) Deleting that row from flyway_schema_history so Flyway can re-apply it later
//      */
//     private void rollbackLastMigration() {
//         String lastVersion = findLastAppliedVersion();
//         if (lastVersion == null) {
//             System.out.println("No applied migrations found.");
//             return;
//         }

//         String rollbackPath = "db/rollback/V" + lastVersion + "__rollback.sql";
//         ClassPathResource rollbackScript = new ClassPathResource(rollbackPath);

//         if (!rollbackScript.exists()) {
//             System.out.printf("No rollback script found: %s%n", rollbackPath);
//             return;
//         }

//         // Execute the rollback SQL
//         new ResourceDatabasePopulator(rollbackScript).execute(this.dataSource);

//         // Remove the last row from Flyway history (Oracle)
//         String deleteSql =
//                 "DELETE FROM " + flywayHistoryTable + " " +
//                 "WHERE success=1 AND version=? AND installed_rank=(" +
//                 "  SELECT MAX(installed_rank) FROM " + flywayHistoryTable + " WHERE version=? AND success=1" +
//                 ")";
//         jdbcTemplate.update(deleteSql, lastVersion, lastVersion);

//         System.out.printf("Rollback complete for version %s%n", lastVersion);
//     }

//     /**
//      * Finds the last successful migration version in Flyway history.
//      * Uses Oracle's FETCH FIRST 1 ROWS ONLY.
//      */
//     private String findLastAppliedVersion() {
//         String sql =
//                 "SELECT version " +
//                 "FROM " + flywayHistoryTable + " " +
//                 "WHERE success=1 " +
//                 "ORDER BY installed_rank DESC " +
//                 "FETCH FIRST 1 ROWS ONLY";

//         return jdbcTemplate.query(sql, rs -> rs.next() ? rs.getString(1) : null);
//     }
// }

package com.tss.flywaydemo.flywaydemo;

import org.flywaydb.core.Flyway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
public class StartupRunner implements CommandLineRunner {

    private final DataSource dataSource;

    public StartupRunner(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) {
        // 1. Setup the Master (The "Public" area)
        Flyway.configure()
                .dataSource(dataSource)
                .schemas("public")
                .locations("classpath:db/migration/master")
                .sqlMigrationPrefix("M")
                .load()
                .migrate();

        // 2. Setup the New Dynamic Schema (The "Private" area)
        String newSchema = "run_" + System.currentTimeMillis();

        Flyway.configure()
                .dataSource(dataSource)
                .schemas(newSchema)
                .createSchemas(true) // Crucial: tells Flyway to create the schema folder
                .locations("classpath:db/migration/tenants")
                .sqlMigrationPrefix("T")
                .load()
                .migrate();

        // 3. Set the context
        TenantContext.setCurrentTenant(newSchema);

        System.out.println("🚀 Startup Complete! Using schema: " + newSchema);
    }
}

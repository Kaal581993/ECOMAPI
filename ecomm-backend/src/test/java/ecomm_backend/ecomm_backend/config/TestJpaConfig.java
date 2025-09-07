package ecomm_backend.ecomm_backend.config;

import java.util.Properties;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

/**
 * Test-specific JPA configuration to override ID generation for H2 compatibility
 */
@TestConfiguration
public class TestJpaConfig {

    @Bean
    @Primary
    public JpaVendorAdapter testJpaVendorAdapter() {
        HibernateJpaVendorAdapter adapter = new HibernateJpaVendorAdapter();
        adapter.setDatabasePlatform("org.hibernate.dialect.H2Dialect");
        adapter.setShowSql(true);
        adapter.setGenerateDdl(true);
        return adapter;
    }

    @Bean
    public Properties testJpaProperties() {
        Properties properties = new Properties();
        properties.setProperty("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        properties.setProperty("hibernate.hbm2ddl.auto", "create-drop");
        properties.setProperty("hibernate.globally_quoted_identifiers", "true");
        // Use IDENTITY generation for H2 instead of sequences
        properties.setProperty("hibernate.id.generator.stored_last_used", "false");
        return properties;
    }
}
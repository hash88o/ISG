package com.programchair;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootApplication
public class ProgramChairApplication implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    public static void main(String[] args) {
        SpringApplication.run(ProgramChairApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 Program Chair Management System Starting...");
        
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("✅ Database connection successful!");
            System.out.println("📊 Database URL: " + connection.getMetaData().getURL());
            System.out.println("👤 Database User: " + connection.getMetaData().getUserName());
            System.out.println("🗄️  Database Product: " + connection.getMetaData().getDatabaseProductName());
            System.out.println("🌐 H2 Console available at: http://localhost:8080/h2-console");
            System.out.println("📖 Use JDBC URL: jdbc:h2:mem:testdb");
            System.out.println("🔑 Username: sa, Password: (empty)");
        } catch (Exception e) {
            System.err.println("❌ Database connection failed: " + e.getMessage());
        }
    }
}
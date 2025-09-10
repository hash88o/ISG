package com.programchair.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/database-info")
@CrossOrigin(origins = "http://localhost:4200")
public class DatabaseInfoController {
    
    @Autowired
    private DataSource dataSource;
    
    @GetMapping("/tables")
    public ResponseEntity<List<String>> getAllTables() {
        List<String> tables = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet rs = metaData.getTables(null, null, "%", new String[]{"TABLE"});
            
            while (rs.next()) {
                tables.add(rs.getString("TABLE_NAME"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(List.of("Error: " + e.getMessage()));
        }
        return ResponseEntity.ok(tables);
    }
    
    @GetMapping("/schema-info")
    public ResponseEntity<Map<String, Object>> getSchemaInfo() {
        Map<String, Object> schemaInfo = new HashMap<>();
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            
            schemaInfo.put("databaseProductName", metaData.getDatabaseProductName());
            schemaInfo.put("databaseProductVersion", metaData.getDatabaseProductVersion());
            schemaInfo.put("url", metaData.getURL());
            schemaInfo.put("userName", metaData.getUserName());
            
            // Count tables by category
            ResultSet rs = metaData.getTables(null, null, "%", new String[]{"TABLE"});
            List<String> allTables = new ArrayList<>();
            while (rs.next()) {
                allTables.add(rs.getString("TABLE_NAME"));
            }
            
            Map<String, List<String>> categorizedTables = new HashMap<>();
            categorizedTables.put("mainEntities", new ArrayList<>());
            categorizedTables.put("relationshipEntities", new ArrayList<>());
            categorizedTables.put("inheritanceEntities", new ArrayList<>());
            categorizedTables.put("joinTables", new ArrayList<>());
            
            for (String table : allTables) {
                if (table.contains("PROGRAM_CHAIR")) {
                    categorizedTables.get("mainEntities").add(table);
                } else if (table.contains("_") && (table.contains("CHAIR") || table.contains("RESEARCH") || table.contains("COMMITTEE"))) {
                    categorizedTables.get("joinTables").add(table);
                } else if (table.contains("PERSON") || table.contains("ACADEMIC") || table.contains("CONTACT")) {
                    categorizedTables.get("inheritanceEntities").add(table);
                } else {
                    categorizedTables.get("relationshipEntities").add(table);
                }
            }
            
            schemaInfo.put("tables", categorizedTables);
            schemaInfo.put("totalTables", allTables.size());
            
        } catch (Exception e) {
            schemaInfo.put("error", e.getMessage());
        }
        
        return ResponseEntity.ok(schemaInfo);
    }
}
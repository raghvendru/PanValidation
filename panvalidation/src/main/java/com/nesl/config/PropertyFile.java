package com.nesl.config;

import java.util.List;
import java.util.Properties;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Component;

import com.nesl.repository.PanApiAuditRepository;

@Component
public class PropertyFile {

    private static Properties dbConfigProperties =
            new Properties();

    private static Properties errorCodeDesc =
            new Properties();

    private final PanApiAuditRepository repository;

    public PropertyFile(
            PanApiAuditRepository repository) {

        this.repository = repository;
    }

    @PostConstruct
    public void loadConfig() {

        List<Object[]> configs =
                repository.getAllConfingPropts("Y");

        for(Object[] row : configs) {

            dbConfigProperties.put(
                    String.valueOf(row[0]),
                    String.valueOf(row[1]));
        }
    }

    @PostConstruct
    public void loadErrorCodes() {

        List<Object[]> errors =
                repository.getErrorCodeDesc("Y");

        for(Object[] row : errors) {

            errorCodeDesc.put(
                    String.valueOf(row[0]),
                    String.valueOf(row[1]));
        }
    }

    public static String getConfingPropts(
            String key) {

        return dbConfigProperties.getProperty(key);
    }

    public static String getErrorCodeDesc(
            String key) {

        return errorCodeDesc.getProperty(key);
    }
}

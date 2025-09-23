package com.nao.jsoncsv.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads application parameters from CLI or from app.properties.
 * Priority: CLI args > app.properties file.
 *
 * Example CLI usage:
 *   java -jar json-to-csv-desktop.jar --input data/input.json --output data/output.csv --delim ;
 *
 * Example app.properties file:
 *   inputJson=data/input/sample-userstories.json
 *   outputCsv=data/output/userstories.csv
 *   delimiter=,
 */
public class AppConfig {
    private String inputJson;
    private String outputCsv;
    private char delimiter = ',';

    /**
     * Creates a configuration based on CLI args or fallback properties.
     * @param args CLI arguments: --input <file> --output <file> --delim <char>
     */
    public AppConfig(String[] args) {
        // 1) Read from CLI
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--input" -> inputJson = safeArg(args, ++i);
                case "--output" -> outputCsv = safeArg(args, ++i);
                case "--delim" -> {
                    String val = safeArg(args, ++i);
                    if (val != null && !val.isEmpty()) delimiter = val.charAt(0);
                }
                default -> { /* ignore unknown flags */ }
            }
        }

        // 2) Fallback to app.properties if needed
        if (inputJson == null || outputCsv == null) {
            Properties props = new Properties();
            try (InputStream is = getClass().getClassLoader().getResourceAsStream("app.properties")) {
                if (is != null) {
                    props.load(is);
                    if (inputJson == null) inputJson = props.getProperty("inputJson");
                    if (outputCsv == null) outputCsv = props.getProperty("outputCsv");
                    String d = props.getProperty("delimiter");
                    if (d != null && !d.isEmpty()) delimiter = d.charAt(0);
                }
            } catch (IOException ignored) {}
        }
    }

    // Avoid ArrayIndexOutOfBounds if a flag comes without value
    private String safeArg(String[] args, int idx) {
        return (idx >= 0 && idx < args.length) ? args[idx] : null;
    }

    public String getInputJson() { return inputJson; }
    public String getOutputCsv() { return outputCsv; }
    public char getDelimiter() { return delimiter; }
}


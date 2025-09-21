package com.technoready.j2c;

import java.nio.file.Path;

public class UserStoriesApp {
    public static void main(String[] args) {
        try {
            Path in, out;
            if (args.length >= 2) {
                in  = Path.of(args[0]);
                out = Path.of(args[1]);
            } else {
                in  = Path.of("data/sample-userstories.json");
                out = Path.of("data/output/userstories.csv");
            }

            CsvWriter.Options opt = new CsvWriter.Options();
            opt.delimiter = ';';      // Cambia a ',' si tu Excel está en inglés/US
            opt.quoteAll  = true;
            opt.writeUtf8Bom = true;

            ConverterService.convert(in, out, opt);

            System.out.println("✅ Conversión completa");
            System.out.println("JSON → " + in.toAbsolutePath());
            System.out.println("CSV  → " + out.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

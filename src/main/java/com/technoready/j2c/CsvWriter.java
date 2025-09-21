package com.technoready.j2c;

import com.opencsv.CSVWriter;

import java.io.*;
        import java.nio.charset.StandardCharsets;
import java.nio.file.*;
        import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Escribe una lista de UserStory a CSV compatible con Excel.
 */
public final class CsvWriter {
    private CsvWriter(){}

    /** Opciones de salida. */
    public static class Options {
        /** En Excel ES suele convenir ';'. En Excel US/EN usa ','. */
        public char delimiter = ';';
        /** Si true, cita todas las celdas. */
        public boolean quoteAll = true;
        /** Escribe BOM UTF-8 para acentos correctos en Excel Windows. */
        public boolean writeUtf8Bom = true;
        /** Incluye encabezado. */
        public boolean includeHeader = true;
    }

    public static void write(Path out, List<UserStory> stories, Options opt) throws IOException {
        Objects.requireNonNull(out, "out");
        if (stories == null) stories = List.of();
        if (opt == null) opt = new Options();

        // Crea carpeta destino si no existe
        if (out.getParent() != null) Files.createDirectories(out.getParent());

        try (OutputStream os = Files.newOutputStream(out);
             OutputStreamWriter ow = new OutputStreamWriter(os, StandardCharsets.UTF_8)) {

            if (opt.writeUtf8Bom) {
                // BOM para que Excel muestre bien tildes/ñ
                ow.write('\uFEFF');
                ow.flush();
            }

            try (CSVWriter csv = new CSVWriter(
                    ow,
                    opt.delimiter,
                    CSVWriter.DEFAULT_QUOTE_CHARACTER,
                    CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                    CSVWriter.DEFAULT_LINE_END
            )) {
                if (opt.includeHeader) {
                    csv.writeNext(new String[]{
                            "id","user","requirement","description","priority",
                            "status","points","createdAt","acceptanceCriteria","tags"
                    }, opt.quoteAll);
                }

                for (UserStory s : stories) {
                    csv.writeNext(new String[]{
                            nz(s.id),
                            nz(s.user),
                            nz(s.requirement),
                            nz(s.description),
                            nz(s.priority),
                            nz(s.status),
                            s.points == null ? "" : String.valueOf(s.points),
                            nz(s.createdAt),
                            join(s.acceptanceCriteria),
                            join(s.tags)
                    }, opt.quoteAll);
                }
            }
        }
    }

    private static String nz(String s) { return s == null ? "" : s; }

    private static String join(List<String> list) {
        if (list == null || list.isEmpty()) return "";
        return list.stream().map(x -> x == null ? "" : x).collect(Collectors.joining(" | "));
    }
}


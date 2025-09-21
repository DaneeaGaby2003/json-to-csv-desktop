package com.technoready.j2c;

import java.nio.file.Path;
import java.util.List;

/** Orquesta la conversión JSON → CSV. */
public final class ConverterService {
    private ConverterService(){}

    public static void convert(Path inJson, Path outCsv, CsvWriter.Options opt) throws Exception {
        List<UserStory> stories = JsonReader.readStories(inJson);
        CsvWriter.write(outCsv, stories, opt);
    }
}

package com.technoready.j2c;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee un archivo JSON y lo convierte a una lista de {@link UserStory}.
 * Formatos soportados en la raíz:
 *  - Array de objetos: [ { ... }, { ... } ]
 *  - Objeto con un array en "stories" o "data": { "stories": [ ... ] }
 *  - Objeto único: { ... } (se devuelve una lista con 1 elemento)
 */
public final class JsonReader {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
            .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);

    private JsonReader() {}

    /**
     * Lee el archivo JSON en {@code path} y retorna las historias.
     * @param path ruta del archivo .json
     * @return lista de historias
     * @throws IOException si el archivo no existe o el formato no es soportado
     */
    public static List<UserStory> readStories(Path path) throws IOException {
        if (path == null) throw new IOException("La ruta es null.");
        if (!Files.exists(path)) throw new IOException("No existe el archivo: " + path);

        JsonNode root = MAPPER.readTree(path.toFile());
        if (root == null || root.isNull()) return List.of();

        if (root.isArray()) {
            return arrayToStories((ArrayNode) root);
        }
        if (root.isObject()) {
            // Admite { "stories": [ ... ] } o { "data": [ ... ] }
            JsonNode arr = root.has("stories") ? root.get("stories") : root.get("data");
            if (arr != null && arr.isArray()) {
                return arrayToStories((ArrayNode) arr);
            }
            // Objeto único -> una sola historia
            return List.of(nodeToStory(root));
        }
        throw new IOException("Raíz JSON no soportada: " + root.getNodeType());
    }

    /* ----------------- helpers ----------------- */

    private static List<UserStory> arrayToStories(ArrayNode array) {
        List<UserStory> out = new ArrayList<>();
        for (JsonNode n : array) out.add(nodeToStory(n));
        return out;
    }

    /** Mapea un JsonNode a UserStory de forma tolerante. */
    private static UserStory nodeToStory(JsonNode n) {
        UserStory s = new UserStory();
        s.id          = text(n, "id");
        s.user        = readUser(n.get("user"));
        s.requirement = text(n, "requirement");
        s.description = text(n, "description");
        s.priority    = text(n, "priority");
        s.status      = text(n, "status");
        s.points      = n.has("points") && n.get("points").canConvertToInt() ? n.get("points").asInt() : null;
        s.createdAt   = text(n, "createdAt");

        // Listas (si no existen, quedan en null/empty)
        s.acceptanceCriteria = MAPPER.convertValue(n.path("acceptanceCriteria"), List.class);
        s.tags               = MAPPER.convertValue(n.path("tags"), List.class);
        return s;
    }

    private static String readUser(JsonNode userNode) {
        if (userNode == null || userNode.isNull()) return null;
        if (userNode.isObject()) {
            // { "name": "Ana", "id": "U-1" } -> usamos el nombre
            return text(userNode, "name");
        }
        // "Ana"
        return userNode.asText(null);
    }

    private static String text(JsonNode n, String field) {
        JsonNode v = (n == null) ? null : n.get(field);
        return (v == null || v.isNull()) ? null : v.asText();
    }
}


package org.example.citytransportationnetwork.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import org.example.citytransportationnetwork.model.Graph;

import java.io.*;
import java.util.List;

public class JsonUtils {

    public static List<Graph> readGraphsFromFile(String fileName) throws IOException {
        Gson gson = new Gson();
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);
        return gson.fromJson(jsonObject.get("graphs"), new TypeToken<List<Graph>>(){}.getType());
    }

    public static void writeJsonResult(String fileName, JsonObject finalResult) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter writer = new FileWriter(fileName);
        gson.toJson(finalResult, writer);
        writer.close();
    }
}

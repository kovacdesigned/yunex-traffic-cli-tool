package com.yunex.traffic.cli;

import java.util.List;
import java.util.ArrayList;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;

public class JsonPersistentStorage implements PersistentStorage {
    private final Path filePath;
    private final Gson gsonParser;

    public JsonPersistentStorage(String fileName) {
        this.filePath = Path.of(fileName);
        this.gsonParser = new Gson();
    }

    @Override
    public List<Intersection> fetchAllIntersections() {
        List<Intersection> intersections = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return intersections;
        }

        try {
            String fileContent = Files.readString(filePath);

            Type listType = new TypeToken<ArrayList<Intersection>>(){}.getType();

            intersections = gsonParser.fromJson(fileContent, listType);
        } catch (IOException e) {
            System.err.println("Error while reading from JSON storage file: " + e.getMessage());
        } catch (JsonSyntaxException e) {
            System.err.println("Error, the file is corrupted or not a valid JSON");
        }

        return intersections;
    }

    @Override
    public void saveIntersection(Intersection intersection) {
        List<Intersection> allIntersections = fetchAllIntersections();

        for (Intersection item : allIntersections) {
            if (item.id() == intersection.id()) {
                System.err.println("Error, ID: " + intersection.id() + " is not unique");
                return;
            }
        }

        allIntersections.add(intersection);
        saveToFile(allIntersections);
    }

    @Override
    public void deleteIntersection(int id) {
        if (!Files.exists(filePath)) {
            System.err.println("Error, no intersections have been saved yet");
            return;
        }

        List<Intersection> allIntersections = fetchAllIntersections();

        boolean successfullyRemoved = allIntersections.removeIf(elem -> elem.id() == id);

        if (!successfullyRemoved) {
            System.err.println("Error deleting intersection ID: " + id + " does not exist");
            return;
        }

        saveToFile(allIntersections);
    }

    private void saveToFile(List<Intersection> intersections) {
        try {
            String jsonFileContent = gsonParser.toJson(intersections);

            Files.writeString(filePath, jsonFileContent);

        } catch (IOException e) {
            System.err.println("Error while writing to JSON storage file: " + e.getMessage());
        }
    }
}

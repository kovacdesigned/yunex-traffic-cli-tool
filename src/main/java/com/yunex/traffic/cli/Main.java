package com.yunex.traffic.cli;

public class Main {
    private static final String FILE_NAME = "intersections-data.json";

    public static void main(String[] args) {
        PersistentStorage storage = new JsonPersistentStorage(FILE_NAME);

        CommandLineHandler handler = new CommandLineHandler(storage);
        handler.executeCommand(args);
    }
}

package com.yunex.traffic.cli;

import java.util.List;

public class CommandLineHandler {
    private final PersistentStorage storage;

    public CommandLineHandler(PersistentStorage storage) {
        this.storage = storage;
    }

    public void executeCommand(String[] args) {
        if (args.length == 0) {
            System.err.println("Error, no command given");
            return;
        }

        String command = args[0];
        switch (command) {
            case "--list-items":
                executeListItems();
                break;
            case "--create":
                executeCreate(args);
                break;
            case "--delete":
                executeDelete(args);
                break;
            default:
                System.err.println("Error, invalid command given");
        }
    }

    private void executeListItems() {
        List<Intersection> allIntersections = storage.fetchAllIntersections();

        System.out.println("List of intersections (" + allIntersections.size() + "):");
        for (Intersection elem: allIntersections) {
            System.out.println("ID: " + elem.id() + ", Street names: " + elem.name());
        }
    }

    private void executeCreate(String[] args) {
        if (args.length < 3) {
            System.err.println("Error, missing arguments");
            return;
        } else if (args.length > 3) {
            System.err.println("Error, too many arguments");
            return;
        }

        Integer id = parseAndValidateId(args[1]);
        if (id == null) {
            return;
        }

        String name = parseAndValidateName(args[2]);
        if (name == null) {
            return;
        }

        Intersection newIntersection = new Intersection(id, name);
        storage.saveIntersection(newIntersection);
    }

    private void executeDelete(String[] args) {
        if (args.length < 2) {
            System.err.println("Error, missing arguments");
            return;
        } else if (args.length > 2) {
            System.err.println("Error, too many arguments");
            return;
        }

        Integer id = parseAndValidateId(args[1]);
        if (id == null) {
            return;
        }

        storage.deleteIntersection(id);
    }

    private Integer parseAndValidateId(String idInput) {
        try {
            int id = Integer.parseInt(idInput);

            if (id < 1000 || id > 99999) {
                System.err.println("Error, ID must be a positive number with 4 or 5 digits");
                return null;
            }

            return id;

        } catch (NumberFormatException e) {
            System.err.println("Error, ID is not an integer");
            return null;
        }
    }

    private String parseAndValidateName(String nameInput) {
        if (!nameInput.contains("/")) {
            System.err.println("Error, the name must contain a slash '/' to separate the streets");
            return null;
        }

        String[] sections = nameInput.split("/", -1);

        if (sections.length != 2) {
            System.err.println("Error, the name must contain exactly one slash '/'");
            return null;
        }

        String street1 = sections[0].trim();
        String street2 = sections[1].trim();

        if (street1.isEmpty() || street2.isEmpty()) {
            System.err.println("Error, street names can not be empty");
            return null;
        }

        return street1 + " / " + street2;
    }
}

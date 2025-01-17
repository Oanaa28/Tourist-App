package org.example;

import java.awt.*;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.HashMap;
import java.util.Objects;

public class Main {
    private static Map<Long, Museum> museums = new HashMap<>();
    public static void main(String[] args) {
        if (args.length == 2) {
            String path = args[0];
            String inputFilePath = args[1];
            String type = new File(inputFilePath).getName().split("_")[0];
            try {
                PathTypes pathType = PathTypes.valueOf(type.toUpperCase());
                System.out.println("Processing type: " + pathType.getValue());

                if (pathType == PathTypes.MUSEUMS) {
                    //System.out.println(fullPath);
                    processMuseumsFile(inputFilePath);
                } else {
                    System.out.println("Unsupported file type for 2-argument mode: " + pathType.getValue());
                }
            } catch (IllegalArgumentException | IOException e) {
                System.err.println("Invalid file type: " + type);
            }
        } else if (args.length == 4) {
            String pathType = args[0];
            String museumsPath = args[1];
            String groupsPath = args[2];
            String eventsPath = args[3];
        } else {
            System.out.println("Proiect 2025");
        }
    }
    private static void processMuseumsFile(String filePath) throws IOException {
        System.out.println("Attempting to process file: " + filePath);
        String inputFilePath = filePath + ".in";
        File file = new File(inputFilePath);
        if (!file.exists() || !file.canRead()) {
            throw new IOException("The file does not exist or cannot be read: " + filePath);
        }

        // calea fisierului de iesire
        String outputFilePath = filePath + ".out";

        try (BufferedReader reader = new BufferedReader(new FileReader(file));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            String line;
            int processedLines = 0;
            int skippedLines = 0;

            while ((line = reader.readLine()) != null) {
                try {
                    // Prelucrează linia
                    line = line.trim();
                    if (!line.startsWith("ADD MUSEUM")) {
                        skippedLines++;
                        continue;
                    }

                    String[] parts = line.split("\\|", -1);
                    if (parts.length != 21) {
                        throw new IllegalArgumentException("Exception: Data is broken. ## " + "(" + line + ")");
                    }
                    long museumCode = Long.parseLong(parts[1].trim());
                    String museumName = parts[2].trim();
                    //commanda|codul entitatii muzeale|denumirea (romana)|judetul|localitatea|unitatea administrativa|adresa|codul postal|telefon|fax|anul infiintarii|URL|e-mail|director|codul institutiei coordonatoare|profilul principal (romana)|codul SIRUTA al localitatii|categoria (romana)|latitudine|longitudine|coordonatele
                    if (!parts[3].isEmpty()) {
                        String county = parts[3].trim();
                    }
                    if (!parts[4].isEmpty()) {
                        String locality = parts[4].trim();
                    }
                    if (!parts[5].isEmpty()) {
                        String adminUnit = parts[5].trim();
                    }
                    if (!parts[6].isEmpty()) {
                        String address = parts[6].trim();
                    }
                    if (!parts[7].isEmpty()) {
                        String codPostal = parts[7].trim();
                    }
                    if (!parts[8].isEmpty()) {
                        String phoneNumber = parts[8].trim();
                    }
                    if (!parts[9].isEmpty()) {
                        String fax = parts[9].trim();
                    }
                    if (!parts[10].isEmpty()) {
                        Integer foundingYear = Integer.parseInt(parts[10].trim());
                    }
                    if (!parts[11].isEmpty()) {
                        String url = parts[11].trim();
                    }
                    if (!parts[12].isEmpty()) {
                        String email = parts[12].trim();
                    }
                    if (!parts[13].isEmpty()) {
                        String managerName = parts[13].trim().split(" ")[0];
                        String managerSurname = parts[13].trim().split(" ")[1];
                        Person manager = new Person(managerName, managerSurname, "manager");

                    }
                    String profile;
                    int sirutaCode;
//                    //Location location = new Location(county, locality, );
//                    // optionale
                    Museum museum = new Museum(museumName, museumCode);
                    museums.put(museumCode, museum);
                    processedLines++;

                    // Scriem muzeul în fișierul de ieșire în formatul dorit
                    writer.write(museumCode + ": " + museumName);
                    writer.newLine();
                } catch (Exception e) {
                    writer.write(e.getMessage());
                    writer.newLine();
                    skippedLines++;
                }
            }

            System.out.println("Processing completed. Successfully added " + processedLines + " museums.");
            if (skippedLines > 0) {
                System.err.println("Skipped " + skippedLines + " invalid lines.");
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath + " - " + e.getMessage());
            throw e; // Propagăm excepția pentru a fi tratată mai sus
        }
    }

    private static void processGroupsFile(String filePath) throws IOException {
        System.out.println("Processing groups from: " + filePath);
        // Implement logic to process groups if necessary
    }

    private static void processEventsFile(String filePath) throws IOException {
        System.out.println("Processing events from: " + filePath);
        // Implement logic to process events if necessary
    }
}

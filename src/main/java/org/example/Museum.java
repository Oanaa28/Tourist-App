package org.example;

import java.util.Map;

public class Museum {
    // obligatorii
    private final String name;
    private final long code;
    private long supervisorCode;
    private Location location;

    // optionale
    private Person manager;
    private Integer foundingYear;
    private String phoneNumber;
    private String fax;
    private String email;
    private String url;
    private String profile;
    public Museum(String name, long code) {
        this.name = name;
        this.code = code;
    }
    public void addMuseum(String line, String museumName, long museumCode, Map<Long, Museum> museums) {
        try {
            if (museumName == null || museumCode < 0) throw new NullPointerException();
            if (!museums.containsKey(museumCode)) {}
            Museum museum = new Museum(museumName, museumCode);
            museums.put(museumCode, museum);
        } catch (NullPointerException e) {
            System.out.println("Exception: Data is broken. ## (" + line + ")");
        } catch (Exception e) { // !!???!?!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
            System.err.println("Exception: Data is broken. ## (" + e.getMessage() + ")");
        }
    }
}

package org.example;

import java.util.Set;

public class Database {
    private static Database database;
    private Database() {

    }
    public static Database getInstance() {
        if (database == null) {
            database = new Database();
        }
        return database;
    }
    private Set<Museum> museums;
    private Set<Group> groups;
    void addMuseum(Museum museum) {
        museums.add(museum);
    }
    void addGroup(Group group) {
        groups.add(group);
    }
    void addMuseums(Set<Museum> museums) {
        this.museums = museums;
    }
    void addGroups(Set<Group> groups) {
        this.groups = groups;
    }

    public static class GroupThresholdException extends RuntimeException {
      public GroupThresholdException(String message) {
        super(message);
      }
    }
}

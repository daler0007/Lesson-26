package main.java.movies.model;

public class Director {
    private String fullName;

    public Director(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName == null ? "" : fullName;
    }

    public String toString() {
        return getFullName();
    }
}

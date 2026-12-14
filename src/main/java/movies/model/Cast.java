package main.java.movies.model;

public class Cast {
    private String fullName;
    private String role;

    public Cast(String fullName, String role) {
        this.fullName = fullName;
        this.role = role;
    }

    public String getFullName() {
        return fullName == null ? "" : fullName;
    }

    public String getRole() {
        return role == null ? "" : role;
    }

    public String toString() {
        return getFullName() + " — " + getRole();
    }
}

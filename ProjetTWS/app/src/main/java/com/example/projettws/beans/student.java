package com.example.projettws.beans;

/**
 * Modèle représentant un étudiant reçu depuis le web service.
 */
public class student {

    private int ID;
    private String lastname, firstname, city, gender;

    public student() {}

    public student(int ID, String lastname, String firstname, String city, String gender) {
        this.ID        = ID;
        this.lastname  = lastname;
        this.firstname = firstname;
        this.city      = city;
        this.gender    = gender;
    }

    // --- Getters ---
    public int    getID()        { return ID; }
    public String getLastname()  { return lastname; }
    public String getFirstname() { return firstname; }
    public String getCity()      { return city; }
    public String getGender()    { return gender; }

    @Override
    public String toString() {
        return "Student{ID=" + ID + ", lastname='" + lastname + "', firstname='" + firstname +
                "', city='" + city + "', gender='" + gender + "'}";
    }
}

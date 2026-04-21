package com.user.service.UserService.entities;

import jakarta.persistence.Id;



public class Hotel {


    @Id
    private String Id;
    private String name;
    private String location;
    private String about;

    public Hotel(String id, String name, String location, String about) {
        Id = id;
        this.name = name;
        this.location = location;
        this.about = about;
    }

    public Hotel() {
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }
}

package com.example.livestockbackend.model;

public class LiveStock {

    private int id;
    private String cattleUniqueId;
    private String cattleType;
    private String cattleImage;
    private String breed;
    private String gender;
    private String age;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getCattleUniqueId() {
        return cattleUniqueId;
    }
    public void setCattleUniqueId(String cattleUniqueId) {
        this.cattleUniqueId = cattleUniqueId;
    }

    public String getCattleType() {
        return cattleType;
    }
    public void setCattleType(String cattleType) {
        this.cattleType = cattleType;
    }

    public String getCattleImage() {
        return cattleImage;
    }
    public void setCattleImage(String cattleImage) {
        this.cattleImage = cattleImage;
    }

    public String getBreed() {
        return breed;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAge() {
        return age;
    }
    public void setAge(String age) {
        this.age = age;
    }
}

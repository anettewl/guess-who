package com.badlogic.guesswho.model;

public class CharacterModel {

    private String name;
    private String gender;
    private String hair;
    private String eyes;
    private boolean glasses;
    private boolean beard;
    private boolean mustache;
    private String shirtColor;
    private String skinColor;
    private String age;

    public CharacterModel(String key) {
        this.name = name;
        this.gender = gender;
        this.hair = hair;
        this.eyes = eyes;
        this.glasses = glasses;
        this.beard = beard;
        this.mustache = mustache;
        this.shirtColor = shirtColor;
        this.skinColor = skinColor;
        this.age = age;
    }

    /**
     * Set the name of the character
     * @param name
     */
    public void setName(String name){
        this.name = name;
    }

    /**
     * Get the name, gender, hair, eyes, glasses, beard, mustache, shirtColor, skinColor, age
     * @return name, gender, hair, eyes, glasses, beard, mustache, shirtColor, skinColor, age
     */
    public String getName() {
        return name;
    }


    public String getGender() {
        return gender;
    }

    public String getHair() {
        return hair;
    }

    public String getEyeColor() {
        return eyes;
    }

    public boolean hasGlasses() {
        return glasses;
    }

    public boolean hasBeard() {
        return beard;
    }

    public boolean hasMustache() {
        return mustache;
    }

    public String getShirtColor() {
        return shirtColor;
    }

    public String getFaceColor() {
        return skinColor;
    }

    public String getAge() {
        return age;
    }
}

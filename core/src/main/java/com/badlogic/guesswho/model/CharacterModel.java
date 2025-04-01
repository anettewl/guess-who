package com.badlogic.guesswho.model;

public class CharacterModel {

    private String name;
    private String gender;
    private String hair;
    private String eyes;
    private String glasses;
    private String beard;
    private String mustache;
    private String shirtColor;
    private String skinColor;
    private String age;
    private String key;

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
        this.key = key;
    }
    public CharacterModel() {
    }

    /**
     * Set the name of the character
     * @param name The name of the character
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
    public String getKey() {
        return key;
    }

    public String getGender() {
        return gender;
    }

    public String getHair() {
        return hair;
    }

    public String getEyes() {
        return eyes;
    }

    public String hasGlasses() {
        return glasses;
    }

    public String hasBeard() {
        return beard;
    }

    public String hasMustache() {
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

    /**
     * Check if the question matches the character
     * @param question The question to check
     * @return True if the question matches the character, false otherwise
     */
    public boolean questionMatch(QuestionsModel question) {
        String field = question.getField();
        String value = question.getValue();
        String actual = null;


        switch (field) {
            case "name":
                actual = name;
                break;

            case "gender":
                actual = gender;
                break;

            case "hair":
                actual = hair;
                break;

            case "eyes":
                actual = eyes;
                break;
            case "glasses":
                actual = glasses;
                break;
            case "beard":
                actual = beard;
                break;
            case "mustache":
                actual = mustache;
                break;
            case "shirtColor":
                actual = shirtColor;
                break;
            case "skinColor":
                actual = skinColor;
                break;
            case "age":
                actual = age;
                break;

        }

        if (value.equals(actual)) {
            return true;
        } else {
            return false;
        }
    }

}

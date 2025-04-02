package com.badlogic.guesswho.model;

public class UserModel {

    public String username;

    public int score;

    public UserModel() {
    }

    public UserModel(String username, int score) {
        this.username = username;
        this.score = score;
    }

    public UserModel(String username) {
        this.username = username;
    }

    // Getters and setters for username and score

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }


    public void setUsername(String username) {
        this.username = username;
    }
}

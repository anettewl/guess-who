package com.badlogic.guesswho.model;

public class GamePinModel {
    private String gamePin;

    public GamePinModel() {
        // Default constructor required for Firebase
    }

    public GamePinModel(String gamePin) {
        this.gamePin = gamePin;
    }

    // Getters and setters for gamePin
    public String getGamePin() {
        return gamePin;
    }


    public void setGamePin(String gamePin) {
        this.gamePin = gamePin;
    }
}

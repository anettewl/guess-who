package com.badlogic.guesswho.model;

import java.util.HashMap;
import java.util.Map;

public class GameSession {
    public String gamePin;
    public Map<String, String> players;
    public Map<String, String> characters;
    public Map<String, String[]> eliminatedCharacters;
    public String winner;

    // **Empty Constructor for Firebase**
    public GameSession() {}

    public GameSession(String creatorUsername) {
        this.players = new HashMap<>();
        this.players.put("Player1", creatorUsername);
        this.characters = new HashMap<>();
        this.winner = null;
    }
}

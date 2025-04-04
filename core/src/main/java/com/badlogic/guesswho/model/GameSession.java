package com.badlogic.guesswho.model;

import java.util.HashMap;
import java.util.Map;

public class GameSession {
    public String gamePin;
    public Map<String, String> players;
    public Map<String, String> characters;
    public Map<String, String[]> eliminatedCharacters;
    public String winner;
    private String question;
    private String turn; // "PLAYER1" or "PLAYER2"
    private String currentTurn;
    private String answer;

    // **Empty Constructor for Firebase**
    public GameSession() {}

    public GameSession(String creatorUsername) {
        this.players = new HashMap<>();
        this.players.put("Player1", creatorUsername);
        this.characters = new HashMap<>();
        this.winner = null;
        //this.question = question;
        this.turn = creatorUsername;
        //this.answer = answer;

        this.turn = "Player1";

    }
    public GameSession(String question, String answer, String currentTurn){
        this.turn = currentTurn;

    }
    public void setQuestion(String question) {
        this.question = question;

    }
    public String getQuestion() {
        return question;
    }
    public void setAnswer(String answer) {
        this.answer = answer;
    }
    public String getAnswer() {
        return answer;
    }
/*
    public void setTurn(String turn)  {
        if (this.turn.equals("Player1")){
            this.turn = "Player2";
        } else {
            this.turn = "Player1";
        }
    }

    public void setTurn1(String turn) {
        this.turn = turn;
    }

 */

    public void toggleTurn() {
        this.turn = this.turn.equals("Player1") ? "Player2" : "Player1";
    }

    public String getTurn() {
        return turn;
    }
}

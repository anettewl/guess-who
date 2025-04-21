package com.badlogic.guesswho;

import com.badlogic.guesswho.model.CharacterModel;
import com.badlogic.guesswho.model.QuestionsModel;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.utils.FirebaseUserCallback;
import com.badlogic.guesswho.utils.GamePinCallback;
import com.badlogic.guesswho.utils.JoinGameCallback;

public interface FirebaseInterface {
    void getRandomCharacter(Consumer<CharacterModel> callback);
    void getQuestions(Consumer<List<QuestionsModel>> callback);
    void readOrWriteUser(String username, FirebaseUserCallback firebaseUserCallback);
    void generateUniqueGamePin(GamePinCallback callback);
    void createGameSession(String gamePin, String username);
    void joinGameSession(String gamePin, String username, JoinGameCallback joinGameCallback);
    void saveSelectedCharacter(String gamePin, String username, String characterName);
    void createQuestion(String question, String gamePin);
    void readQuestion(String gamePin, Consumer<String> callback);
    void updateUserScore(String username, int newScore);
    void getTopUsers(Consumer<List<UserModel>> callback);
    void getChosenCharacter(String player, String gamePin, Consumer<String> callback);
    void terminateGame(String gamePin);
    void readAnswer(String gamePin, Consumer<String> callback);
    void createAnswer(String answer, String gamePin);
    void listenForTurnChange(String gamePin, Consumer<String> callback);
    void toggleTurnFB(String gamePin);
    void clearQA(String gamePin);
    void listenForOpponentWin(String gamePin, String yourUsername, BiConsumer<String, String> onLossCallback);
}

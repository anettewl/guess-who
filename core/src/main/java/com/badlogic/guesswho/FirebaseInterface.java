package com.badlogic.guesswho;

import com.badlogic.guesswho.model.QuestionsModel;

import java.util.List;
import java.util.function.Consumer;

import com.badlogic.guesswho.utils.FirebaseUserCallback;
import com.badlogic.guesswho.utils.GamePinCallback;
import com.badlogic.guesswho.utils.JoinGameCallback;

public interface FirebaseInterface {
    public void SomeFunction();
    public void FirebaseTest(String username);
//    public void SetOnValueBasedListener();
//    public void SetValueInDB(String target, String value);





    void getRandomCharacter();
    void getQuestions(Consumer<List<QuestionsModel>> callback);

    // Read or write user data
    void readOrWriteUser(String username, FirebaseUserCallback firebaseUserCallback);
    void generateUniqueGamePin(GamePinCallback callback);
    void createGameSession(String gamePin, String username);
    void joinGameSession(String gamePin, String username, JoinGameCallback joinGameCallback);
}

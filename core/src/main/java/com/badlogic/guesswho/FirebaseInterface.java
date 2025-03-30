package com.badlogic.guesswho;

import com.badlogic.guesswho.model.QuestionsModel;

import java.util.List;
import java.util.function.Consumer;

public interface FirebaseInterface {
    public void SomeFunction();
    public void FirebaseTest();
//    public void SetOnValueBasedListener();
//    public void SetValueInDB(String target, String value);



    void getRandomCharacter();
    void getQuestions(Consumer<List<QuestionsModel>> callback);
}

package com.badlogic.guesswho.lwjgl3;

import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.model.QuestionsModel;

import java.util.List;
import java.util.function.Consumer;
import com.badlogic.guesswho.utils.FirebaseUserCallback;

public class DesktopFB implements FirebaseInterface {

    @Override
    public void SomeFunction() {
        System.out.println("bruh");
    }

    @Override
    public void FirebaseTest() {

    }
    public void getRandomCharacter() {
    }

    @Override
    public void getQuestions(Consumer<List<QuestionsModel>> callback) {

    }

    @Override
    public void loginOrCreateUser(String username, FirebaseUserCallback callback) {

    }


//    @Override
//    public void SetOnValueBasedListener() {
//
//    }
//
//    @Override
//    public void SetValueInDB(String target, String value) {
//
//    }
}

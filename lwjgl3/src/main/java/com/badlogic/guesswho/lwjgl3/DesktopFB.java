package com.badlogic.guesswho.lwjgl3;

import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.model.QuestionsModel;

import java.util.List;
import java.util.function.Consumer;
import com.badlogic.guesswho.utils.FirebaseUserCallback;

public class DesktopFB implements FirebaseInterface {


    public void getRandomCharacter() {
    }

    @Override
    public void getQuestions(Consumer<List<QuestionsModel>> callback) {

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

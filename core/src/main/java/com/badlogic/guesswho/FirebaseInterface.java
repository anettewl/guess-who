package com.badlogic.guesswho;

import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.utils.FirebaseUserCallback;

public interface FirebaseInterface {
    public void SomeFunction();
    public void FirebaseTest(String username);
//    public void SetOnValueBasedListener();
//    public void SetValueInDB(String target, String value);





    void getRandomCharacter();
    void getQuestions();

    // Read or write user data
    void readOrWriteUser(String username, FirebaseUserCallback firebaseUserCallback);
}

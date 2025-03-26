package com.badlogic.guesswho.android;

import android.util.Log;

import com.badlogic.guesswho.FirebaseInterface;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AndroidFB implements FirebaseInterface {
    FirebaseDatabase database;
    DatabaseReference myRef;

    public AndroidFB(){
        database = FirebaseDatabase.getInstance("https://guess-who-cecd6-default-rtdb.europe-west1.firebasedatabase.app/");
        myRef = database.getReference("message");
    }
    @Override
    public void SomeFunction() {
        Log.d("Test", "Function called successfully!");
    }

    @Override
    public void FirebaseTest() {
        if (myRef != null){
            myRef.setValue("Test backend connection");
        } else {
            System.out.println("Database reference was not set");
        }
    }
//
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

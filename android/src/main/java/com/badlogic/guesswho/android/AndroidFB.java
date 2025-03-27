package com.badlogic.guesswho.android;

import android.util.Log;

import androidx.annotation.NonNull;

import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.model.CharacterModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AndroidFB implements FirebaseInterface {
    FirebaseDatabase database;
    DatabaseReference myRef;
    DatabaseReference charactersRef;


    public AndroidFB(){
        database = FirebaseDatabase.getInstance("https://guess-who-cecd6-default-rtdb.europe-west1.firebasedatabase.app/");
        myRef = database.getReference("message");
        charactersRef = database.getReference("Characters");
    }
    @Override
    public void SomeFunction() {
        Log.d("Test", "Function called successfully!");
    }

    @Override
    public void FirebaseTest() {
        if (myRef != null){
            myRef.setValue("Some creative message");
        } else {
            System.out.println("Database reference was not set");
        }
    }


    /**
     * Get a random character from the database
     */
    public void getRandomCharacter() {
        charactersRef.addListenerForSingleValueEvent(new ValueEventListener() { //
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<DataSnapshot> characterList = new ArrayList<>();

                for (DataSnapshot characterSnapshot : snapshot.getChildren()) {
                    characterList.add(characterSnapshot);
                }

                if (!characterList.isEmpty()) {
                    Random random = new Random();
                    DataSnapshot randomCharacter = characterList.get(random.nextInt(characterList.size()));

                    String key = randomCharacter.getKey();
                    String name = randomCharacter.child("name").getValue(String.class);
                    String age = randomCharacter.child("age").getValue(String.class);
                    String gender = randomCharacter.child("gender").getValue(String.class);
                    String hair = randomCharacter.child("hair").getValue(String.class);
                    String eyes = randomCharacter.child("eyes").getValue(String.class);
                    boolean glasses = Boolean.TRUE.equals(randomCharacter.child("glasses").getValue(Boolean.class));
                    boolean beard = Boolean.TRUE.equals(randomCharacter.child("beard").getValue(Boolean.class));
                    boolean mustache = Boolean.TRUE.equals(randomCharacter.child("mustache").getValue(Boolean.class));
                    String shirtColor = randomCharacter.child("shirtColor").getValue(String.class);
                    String skinColor = randomCharacter.child("skinColor").getValue(String.class);

                    Log.d("Character", "Random character: " + name + " (Key: " + key + ")");

                } else {
                    Log.d("Character", "No characters found in database.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Character", "Error loading characters", error.toException());
            }
        });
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

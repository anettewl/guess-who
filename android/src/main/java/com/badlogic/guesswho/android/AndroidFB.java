package com.badlogic.guesswho.android;

import android.util.Log;

import androidx.annotation.NonNull;

import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.model.CharacterModel;
import com.badlogic.guesswho.model.QuestionsModel;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.utils.FirebaseUserCallback;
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
    DatabaseReference questionsRef;


    public AndroidFB(){
        database = FirebaseDatabase.getInstance("https://guess-who-cecd6-default-rtdb.europe-west1.firebasedatabase.app/");
        myRef = database.getReference("message");
        charactersRef = database.getReference("Characters");
        questionsRef = database.getReference("Questions");
    }
    @Override
    public void SomeFunction() {
        Log.d("Test", "Function called successfully!");
    }

    @Override
    public void FirebaseTest(String username) {
        if (myRef != null){
            myRef.setValue("Firebase test string");
        } else {
            System.out.println("Database reference was not set");
        }
    }


    /**
     * Get a random character from the database
     */
    public void getRandomCharacter() {
        charactersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<CharacterModel> characterList = new ArrayList<>();

                for (DataSnapshot characterSnapshot : snapshot.getChildren()) {
                    CharacterModel character = characterSnapshot.getValue(CharacterModel.class);
                    characterList.add(character);
                }

                if (!characterList.isEmpty()) {
                    Random random = new Random();
                    CharacterModel randomCharacter = characterList.get(random.nextInt(characterList.size()));

                    Log.d("Character", "Random character: " + randomCharacter.getName() + " (hair: " + randomCharacter.getHair()+")");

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

    /**
     * Get all questions from the database
     */
    public void getQuestions() {
        questionsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<QuestionsModel> questionList = new ArrayList<>();

                for (DataSnapshot questionSnapshot : snapshot.getChildren()) {
                    QuestionsModel question = questionSnapshot.getValue(QuestionsModel.class);
                    questionList.add(question);
                }

                if (questionList.isEmpty()) {
                    Log.d("Questions", "No questions found in database.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Questions", "Error loading questions", error.toException());
            }
        });
    }

    /**
     * Read a user from the database or create a new one if it doesn't exist
     * @param username The username of the user
     * @param callback The callback to be called when the user is loaded or created
     */
    public void readOrWriteUser(String username, FirebaseUserCallback callback) {
        DatabaseReference userRef = database.getReference("users/" + username);
        userRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    UserModel user = snapshot.getValue(UserModel.class);
                    callback.onUserLoaded(user);
                } else {
                    UserModel newUser = new UserModel(username, 0);
                    userRef.setValue(newUser);
                    callback.onUserCreated(newUser);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                System.err.println("Firebase error: " + error.getMessage());
                callback.onError(error.toException());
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

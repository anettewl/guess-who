package com.badlogic.guesswho.android;

import android.util.Log;

import androidx.annotation.NonNull;

import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.model.CharacterModel;
import com.badlogic.guesswho.model.GamePinGenerator;
import com.badlogic.guesswho.model.GameSession;
import com.badlogic.guesswho.model.QuestionsModel;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.utils.FirebaseUserCallback;
import com.badlogic.guesswho.utils.GamePinCallback;
import com.badlogic.guesswho.utils.JoinGameCallback;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class AndroidFB implements FirebaseInterface {
    FirebaseDatabase database;
    DatabaseReference myRef;
    DatabaseReference charactersRef;
    DatabaseReference questionsRef;
    DatabaseReference gamesessionRef;
    DatabaseReference answersRef;
    private ValueEventListener answerListener;
    private ValueEventListener questionListener;


    public AndroidFB(){
        database = FirebaseDatabase.getInstance("https://guess-who-cecd6-default-rtdb.europe-west1.firebasedatabase.app/");
        myRef = database.getReference("message");
        charactersRef = database.getReference("Characters");
        questionsRef = database.getReference("Questions");
        gamesessionRef = database.getReference("Gamesessions");
        answersRef = gamesessionRef.child("Answers");

    }

    /**
     * Get a random character from the database
     */
    public void getRandomCharacter(Consumer<CharacterModel> callback) {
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
                    callback.accept(randomCharacter);
                    System.out.println("Guess this one: " + randomCharacter.getName());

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
    @Override
    public void getQuestions(Consumer<List<QuestionsModel>> callback) {
        questionsRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<QuestionsModel> questionList = new ArrayList<>();

                for (DataSnapshot questionSnapshot : snapshot.getChildren()) {
                    QuestionsModel question = questionSnapshot.getValue(QuestionsModel.class);
                    if (question != null) {
                        questionList.add(question);
                    }
                }

                callback.accept(questionList); // <-- send data back
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Questions", "Error loading questions", error.toException());
                callback.accept(new ArrayList<>()); // still call it to avoid hanging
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
                    newUser.setUsername(username);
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

    public void generateUniqueGamePin(GamePinCallback callback) {
        String pin = GamePinGenerator.generateGamePin();
        gamesessionRef.child(pin).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    generateUniqueGamePin(callback);
                } else {
                    callback.onPinGenerated(pin);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                callback.onError(error.getMessage());
            }
        });
    }

    public void createGameSession(String gamePin, String username){
        DatabaseReference sessionRef = gamesessionRef.child(gamePin);
        sessionRef.setValue(new GameSession(username));
    }

    public void joinGameSession(String gamePin, String username, JoinGameCallback callback){
        DatabaseReference sessionRef = gamesessionRef.child(gamePin).child("players");

        sessionRef.addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists() && snapshot.getChildrenCount() < 2) {
                    sessionRef.child("Player2").setValue(username);
                    callback.onSuccess();
                } else {
                    callback.onError("The game is full or does not exist.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                callback.onError("Error loading game session:" + error.getMessage());
            }
        });
    }

    public void saveSelectedCharacter(String gamePin, String username, String characterName) {
        DatabaseReference sessionRef = gamesessionRef.child(gamePin);

        sessionRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                GameSession gameSession = snapshot.getValue(GameSession.class);

                if (gameSession != null && gameSession.players != null) {
                    String playerKey = null;

                    // Find the correct player slot (Player1 or Player2)
                    for (Map.Entry<String, String> entry : gameSession.players.entrySet()) {
                        if (entry.getValue().equals(username)) {
                            playerKey = entry.getKey();
                            break;
                        }
                    }

                    if (playerKey != null) {
                        sessionRef.child("characters").child(playerKey).setValue(characterName);
                        Log.d("Firebase", "Character " + characterName + " saved for " + username + " in " + playerKey);
                    } else {
                        Log.e("Firebase", "User is not assigned a player slot.");
                    }
                } else {
                    Log.e("Firebase", "Game session or players map is null.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Error updating character selection", error.toException());
            }
        });
    }


    /**
     * Create a question in the database
     * @param question The question to be created
     */
    public void createQuestion(String question, String gamePin) {
        DatabaseReference questionsMultiRef = gamesessionRef.child(gamePin).child("Question");
        questionsMultiRef.setValue(question);
    }

    /**
     * Read a question from the database
     * @param callback The callback to be called when the question is loaded
     * @param gamePin The game pin of the game
     */
    public void readQuestion(String gamePin, Consumer<String> callback){
        DatabaseReference questionsMultiRef = gamesessionRef.child(gamePin).child("Question");
        if (questionListener != null) {
            questionsMultiRef.removeEventListener(questionListener);
        }

        questionListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String question = snapshot.getValue(String.class);
                    callback.accept(question);
                } else {
                    System.out.println("No question found.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                System.err.println("Firebase error: " + error.getMessage());
            }
        };
        questionsMultiRef.addValueEventListener(questionListener);
    }

    @Override
    public void updateUserScore(String username, int newScore) {
        database.getReference("users/" + username + "/score").setValue(newScore);
    }

    @Override
    public void getTopUsers(Consumer<List<UserModel>> callback) {
        database.getReference("users")
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    List<UserModel> users = new ArrayList<>();

                    for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                        UserModel user = userSnapshot.getValue(UserModel.class);
                        if (user != null) {
                            users.add(user);
                        }
                    }

                    users.sort(Comparator.comparing(UserModel::getScore).reversed());

                    if (users.size() > 10) {
                        users = users.subList(0, 10);
                    }
                    callback.accept(users);
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    System.err.println("Failed to load users: " + error.getMessage());
                    callback.accept(new ArrayList<>());
                }
            });

    }

    /**
     * Create an answer in the database
     * @param answer The answer to be responded
     * @param gamePin The game pin of the game
     */
    public void createAnswer(String answer, String gamePin) {
        DatabaseReference answersRef = gamesessionRef.child(gamePin).child("Answer");
        answersRef.setValue(answer);
    }

    /**
     * Read an answer from the database
     * @param callback The callback to be called when the answer is loaded
     * @param gamePin The game pin of the game
     */
    public void readAnswer(String gamePin, Consumer<String> callback){
        DatabaseReference answersRef = gamesessionRef.child(gamePin).child("Answer");
        if (answerListener != null) {
            answersRef.removeEventListener(answerListener);
        }
        answerListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String answer = snapshot.getValue(String.class);
                    callback.accept(answer);
                }
                else {
                    System.out.println("No answer found.");
                }

            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                System.err.println("Firebase error: " + error.getMessage());
            }
        };
        answersRef.addValueEventListener(answerListener);
    }

    public void getChosenCharacter(String player, String gamePin, Consumer<String> callback) {
        DatabaseReference sessionRef = gamesessionRef.child(gamePin).child("characters").child("Player"+player);
        sessionRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String chosenCharacter = snapshot.getValue(String.class);
                    callback.accept(chosenCharacter);
                    Log.d("Firebase", "Fetched chosen character: " + chosenCharacter);
                } else {
                    Log.e("Firebase", "No chosen character found for Player"+player);
                    callback.accept("No character selected.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Error fetching chosen character", error.toException());
                callback.accept(null);
            }
        });
    }

    @Override
    public void terminateGame(String gamePin) {
        DatabaseReference sessionRef = gamesessionRef.child(gamePin);
        sessionRef.removeValue((error, ref) -> {
            if (error != null) {
                Log.e("Firebase", "Failed to terminate game: " + error.getMessage());
            } else {
                Log.d("Firebase", "Game session " + gamePin + " terminated.");
            }
        });
    }

    public void toggleTurnFB(String gamePin) {
        DatabaseReference sessionRef = gamesessionRef.child(gamePin);
        sessionRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                GameSession gameSession = snapshot.getValue(GameSession.class);
                if (gameSession != null) {
                    gameSession.toggleTurn(); // Flip the turn value
                    sessionRef.child("turn").setValue(gameSession.getTurn());
                    Log.d("Firebase", "Turn toggled. New turn: " + gameSession.getTurn());
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Failed to toggle turn", error.toException());
            }
        });
    }

    public void listenForTurnChange(String gamePin, Consumer<String> callback) {
        DatabaseReference turnRef = gamesessionRef.child(gamePin).child("turn");
        turnRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String newTurn = snapshot.getValue(String.class);
                    callback.accept(newTurn);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Failed to listen for turn change", error.toException());
            }
        });
    }

    public void clearQA(String gamePin) {
        DatabaseReference sessionRef = gamesessionRef.child(gamePin);
        sessionRef.child("Question").removeValue();
        sessionRef.child("Answer").removeValue();
    }

    public void listenForOpponentWin(String gamePin, String yourUsername, BiConsumer<String, String> onLossCallback) {
        DatabaseReference playersRef = gamesessionRef.child(gamePin).child("players");

        playersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String opponentUsername = null;

                for (DataSnapshot playerSnapshot : snapshot.getChildren()) {
                    String username = playerSnapshot.getValue(String.class);
                    if (username != null && !username.equals(yourUsername)) {
                        opponentUsername = username;
                        break;
                    }
                }

                if (opponentUsername == null) {
                    Log.e("Firebase", "Opponent not found.");
                    return;
                }

                DatabaseReference opponentScoreRef = database.getReference("users/" + opponentUsername + "/score");

                String finalOpponentUsername = opponentUsername;
                opponentScoreRef.addValueEventListener(new ValueEventListener() {
                    int lastScore = -1; // -1 so the first fetch doesn't trigger a loss

                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            int currentScore = snapshot.getValue(Integer.class);

                            if (lastScore != -1 && currentScore > lastScore) {
                                Log.d("Firebase", "Opponent score increased – you lost!");

                                // Fetch opponent's character and then call the callback
                                getPlayerNumberFromUsername(gamePin, finalOpponentUsername, playerNumber -> {
                                    if (playerNumber != null) {
                                        getChosenCharacter(playerNumber, gamePin, chosenChar -> {
                                            onLossCallback.accept(finalOpponentUsername, chosenChar);
                                        });
                                    } else {
                                        Log.e("Firebase", "Failed to get opponent player number");
                                    }
                                });
                            }

                            lastScore = currentScore;
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.e("Firebase", "Failed to listen for opponent score", error.toException());
                    }
                });
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Failed to find opponent", error.toException());
            }
        });
    }

    public void getPlayerNumberFromUsername(String gamePin, String username, Consumer<String> callback) {
        DatabaseReference playersRef = gamesessionRef.child(gamePin).child("players");

        playersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot playerSnapshot : snapshot.getChildren()) {
                    String playerKey = playerSnapshot.getKey(); // "Player1" or "Player2"
                    String playerUsername = playerSnapshot.getValue(String.class);

                    if (username.equals(playerUsername)) {
                        // Extract just the number from "Player1" → "1"
                        String playerNumber = playerKey.replace("Player", "");
                        callback.accept(playerNumber);
                        return;
                    }
                }

                Log.e("Firebase", "Username " + username + " not found in session " + gamePin);
                callback.accept(null);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Error getting player number", error.toException());
                callback.accept(null);
            }
        });
    }

}

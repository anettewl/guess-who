package com.badlogic.guesswho.model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.CharacterCard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class CharacterManager {
    private ArrayList<CharacterCard> characterCards;
    private ArrayList<Character> allCharacters;
    private boolean isMultiplayer;
    private CharacterCard bottomCharacterCard;

    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private String gamePin;


    private static final float[][] SINGLEPLAYER_POSITIONS = {
        {104, 1970}, {334, 1970}, {562, 1970}, {794, 1970},
        {104, 1710}, {334, 1710}, {562, 1710}, {794, 1710},
        {104, 1450}, {334, 1450}, {562, 1450}, {794, 1450},
        {104, 1190}, {334, 1190}, {562, 1190}, {794, 1190}

    };
    private static final float[][] MULTIPLAYER_POSITIONS = {
        {104, 1586}, {334, 1586}, {562, 1586}, {794, 1586},
        {104, 1326}, {334, 1326}, {562, 1326}, {794, 1326},
        {104, 1066}, {334, 1066}, {562, 1066}, {794, 1066},
        {104, 806}, {334, 806}, {562, 806}, {794, 806}
    };

    public CharacterManager(boolean isMultiplayer, String gamePin) {
        this.isMultiplayer = isMultiplayer;
        this.gamePin = gamePin;
        characterCards = new ArrayList<>();
        allCharacters = new ArrayList<>();
        loadCharacters();
        selectRandomCharacters();
    }

    public void loadCharacters() {
        allCharacters.add(new Character("Andre", "Characters/Andre.png"));
        allCharacters.add(new Character("Chloe", "Characters/Chloe.png"));
        allCharacters.add(new Character("Dante", "Characters/Dante.png"));
        allCharacters.add(new Character("Dwight", "Characters/Dwight.png"));
        allCharacters.add(new Character("Iris", "Characters/Iris.png"));
        allCharacters.add(new Character("James", "Characters/James.png"));
        allCharacters.add(new Character("Kim", "Characters/Kim.png"));
        allCharacters.add(new Character("Kris", "Characters/Kris.png"));
        allCharacters.add(new Character("Mark", "Characters/Mark.png"));
        allCharacters.add(new Character("Nick", "Characters/Nick.png"));
        allCharacters.add(new Character("Nora", "Characters/Nora.png"));
        allCharacters.add(new Character("Philip", "Characters/Philip.png"));
        allCharacters.add(new Character("Samar", "Characters/Samar.png"));
        allCharacters.add(new Character("Sara", "Characters/Sara.png"));
        allCharacters.add(new Character("Stacy", "Characters/Stacy.png"));
        allCharacters.add(new Character("Victoria", "Characters/Victoria.png"));
    }

    private void selectRandomCharacters() {
        Collections.shuffle(allCharacters, new Random());

        float[][] positions = isMultiplayer ? MULTIPLAYER_POSITIONS : SINGLEPLAYER_POSITIONS;

        for (int i = 0; i < 16; i++) {
            Character selectedCharacter = allCharacters.get(i);
            float x = positions[i][0];
            float y = positions[i][1];
            characterCards.add(new CharacterCard(selectedCharacter, y, x, false));
        }
    }

    public void render(SpriteBatch sb, ShapeRenderer shapeRenderer) {
        for (CharacterCard card : characterCards) {
            card.render(sb, shapeRenderer);
        }
        if (gamePin != null) {
            bottomCharacterCard.render(sb, shapeRenderer);
        }
    }

    public void render(SpriteBatch sb, ShapeRenderer shapeRenderer, boolean isWinner) {
        bottomCharacterCard.render(sb, shapeRenderer);
    }

    public void dispose() {
        for (CharacterCard card : characterCards) {
            card.dispose();
        }
        if (bottomCharacterCard != null) {
            bottomCharacterCard.dispose();
        }
    }

    public ArrayList<CharacterCard> getCharacterCards() {
        return characterCards;
    }

    public List<Character> getAllCharacters() {
        return allCharacters;
    }

    public void setBottomCharacterCard(Character character) {
        float bottomX = 130;
        float bottomY = 230;
        float bottomWidth = 346;
        float bottomHeight = 400;

        bottomCharacterCard = new CharacterCard(
            character,
            bottomY,
            bottomX,
            bottomWidth,
            bottomHeight,
            true);
    }

    public void setWinningCharacterCard(Character character) {
        float bottomWidth = 385;
        float bottomHeight = bottomWidth * (400/346f);
        float bottomX = GuessWho.WIDTH/2f - bottomWidth/2f;
        float bottomY = GuessWho.HEIGHT/2f;

        bottomCharacterCard = new CharacterCard(
            character,
            bottomY,
            bottomX,
            bottomWidth,
            bottomHeight,
            true);
    }



}

package com.badlogic.guesswho.model;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.guesswho.view.CharacterCard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class CharacterManager {
    private ArrayList<CharacterCard> characterCards;
    private ArrayList<Character> allCharacters;
    private boolean isMultiplayer;

    private static final float[][] SINGLEPLAYER_POSITIONS = {
        {104, 1967}, {334, 1967}, {562, 1967}, {794, 1967},
        {104, 1710}, {334, 1710}, {562, 1710}, {794, 1710},
        {104, 1450}, {334, 1450}, {562, 1450}, {794, 1450},
        {104, 1190}, {334, 1190}, {562, 1190}, {794, 1190}

    };
    private static final float[][] MULTIPLAYER_POSITIONS = {
        {104, 1967}, {334, 1967}, {562, 1967}, {794, 1967},
        {104, 1710}, {334, 1710}, {562, 1710}, {794, 1710},
        {104, 1450}, {334, 1450}, {562, 1450}, {794, 1450},
        {104, 1190}, {334, 1190}, {562, 1190}, {794, 1190}
    };

    public CharacterManager(boolean isMultiplayer) {
        this.isMultiplayer = isMultiplayer;
        characterCards = new ArrayList<>();
        allCharacters = new ArrayList<>();
        loadCharacters();
        selectRandomCharacters();
    }

    public void loadCharacters() {
        allCharacters.add(new Character("Andre", "Characters/Andre.png"));
        allCharacters.add(new Character("Annalise", "Characters/Annalise.png"));
        allCharacters.add(new Character("Arthur", "Characters/Arthur.png"));
        allCharacters.add(new Character("Bill", "Characters/Bill.png"));
        allCharacters.add(new Character("Chloe", "Characters/Chloe.png"));
        allCharacters.add(new Character("Dante", "Characters/Dante.png"));
        allCharacters.add(new Character("Dwight", "Characters/Dwight.png"));
        allCharacters.add(new Character("Elisabeth", "Characters/Elisabeth.png"));
        allCharacters.add(new Character("Iris", "Characters/Iris.png"));
        allCharacters.add(new Character("Jake", "Characters/Jake.png"));
        allCharacters.add(new Character("James", "Characters/James.png"));
        allCharacters.add(new Character("Kim", "Characters/Kim.png"));
        allCharacters.add(new Character("Kris", "Characters/Kris.png"));
        allCharacters.add(new Character("Liliana", "Characters/Liliana.png"));
        allCharacters.add(new Character("Mark", "Characters/Mark.png"));
        allCharacters.add(new Character("Miranda", "Characters/Miranda.png"));
        allCharacters.add(new Character("Nick", "Characters/Nick.png"));
        allCharacters.add(new Character("Nora", "Characters/Nora.png"));
        allCharacters.add(new Character("Philip", "Characters/Philip.png"));
        allCharacters.add(new Character("Samar", "Characters/Samar.png"));
        allCharacters.add(new Character("Sara", "Characters/Sara.png"));
        allCharacters.add(new Character("Stacy", "Characters/Stacy.png"));
        allCharacters.add(new Character("Tony", "Characters/Tony.png"));
        allCharacters.add(new Character("Victoria", "Characters/Victoria.png"));
    }

    private void selectRandomCharacters() {
        Collections.shuffle(allCharacters, new Random());

        float[][] positions = isMultiplayer ? MULTIPLAYER_POSITIONS : SINGLEPLAYER_POSITIONS;

        for (int i = 0; i < 16; i++) {
            Character selectedCharacter = allCharacters.get(i);
            float x = positions[i][0];
            float y = positions[i][1];
            characterCards.add(new CharacterCard(selectedCharacter, y, x));
        }
    }

    public void render(SpriteBatch sb, ShapeRenderer shapeRenderer) {
        for (CharacterCard card : characterCards) {
            card.render(sb, shapeRenderer);
        }
    }

    public void dispose() {
        for (CharacterCard card : characterCards) {
            card.dispose();
        }
    }

    public ArrayList<CharacterCard> getCharacterCards() {
        return characterCards;
    }
}

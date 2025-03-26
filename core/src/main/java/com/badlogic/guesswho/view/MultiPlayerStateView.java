package com.badlogic.guesswho.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class MultiPlayerStateView {

    private final Texture sendButton;

    private final Texture noButton;

    private final Texture grid;

    private final Texture title;
    private final Texture yesButton;
    private final Texture typeField;

    public MultiPlayerStateView() {

        grid = new Texture("GameFeatures/GridView.png");
        title = new Texture("SubTitles/TypeYourQuestion.png");
        sendButton = new Texture("Buttons/Send.png");
        noButton = new Texture("Buttons/NoButton.png");
        yesButton = new Texture("Buttons/YesButton.png");
        typeField = new Texture("GameFeatures/TypeField.png");

    }

    public void render(SpriteBatch sb, Viewport viewport) {
        sb.setProjectionMatrix(viewport.getCamera().combined);
        sb.begin();

        float gridWidth = GuessWho.WIDTH * 0.85f;
        float gridHeight = GuessWho.HEIGHT * 0.50f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.30f;

        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        float titleWidth = GuessWho.WIDTH * 0.55f;
        float titleHeight = titleWidth * (10f / 100f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = gridY - titleHeight - 100f;

        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        float typeFieldWidth = GuessWho.WIDTH * 0.85f;
        float typeFieldHeight = typeFieldWidth * (10f / 50f);
        float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
        float typeFieldY = titleY - typeFieldHeight - 80f;

        sb.draw(typeField, typeFieldX, typeFieldY, typeFieldWidth, typeFieldHeight);


        float buttonWidth = GuessWho.WIDTH * 0.35f;
        float buttonHeight = buttonWidth * (39f / 102f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float sendButtonY = GuessWho.HEIGHT * 0.03f;

        sb.draw(sendButton, buttonX, sendButtonY, buttonWidth, buttonHeight);

        sb.end();
    }


    public void dispose() {
        grid.dispose();
        sendButton.dispose();
        title.dispose();
        yesButton.dispose();
        noButton.dispose();
        typeField.dispose();
    }
}

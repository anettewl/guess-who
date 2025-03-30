package com.badlogic.guesswho.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.CharacterManager;

public class SingleplayerView {

    private final Stage stage;
    private final Texture grid;
    private final Texture sendButton;
    private final Texture placeholderQuestion;
    private final Texture title;
    private final CharacterManager characterManager;
    private final ShapeRenderer shapeRenderer;

    public SingleplayerView(Viewport viewport) {
        this.stage = new Stage(viewport);
        this.grid = new Texture("GameFeatures/GridView.png");
        this.title = new Texture("SubTitles/WhatIsYourQuestion_.png");
        this.placeholderQuestion = new Texture("GameFeatures/PlaceholderQuestion.png");
        this.sendButton = new Texture("Buttons/Send.png");
        this.characterManager = new CharacterManager(false);
        this.shapeRenderer = new ShapeRenderer();
    }

    public void render(SpriteBatch sb, Viewport viewport) {
        viewport.apply();
        sb.setProjectionMatrix(viewport.getCamera().combined);

        sb.begin();
        float vw = GuessWho.WIDTH;
        float vh = GuessWho.HEIGHT;

        float gridWidth = vw * 0.90f;
        float gridHeight = vh * 0.45f;
        float gridX = (vw - gridWidth) / 2f;
        float gridY = vh * 0.46f;
        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        float titleWidth = vw * 0.55f;
        float titleHeight = titleWidth * 0.10f;
        float titleX = (vw - titleWidth) / 2f;
        float titleY = gridY - titleHeight - 60f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        float placeholderQuestionWidth = vw * 0.85f;
        float placeholderQuestionHeight = placeholderQuestionWidth * (224f / 360f);
        float placeholderQuestionX = (vw - placeholderQuestionWidth) / 2f;
        float placeholderQuestionY = titleY - placeholderQuestionHeight - 20f;
        sb.draw(placeholderQuestion, placeholderQuestionX, placeholderQuestionY, placeholderQuestionWidth, placeholderQuestionHeight);

        float buttonWidth = vw * 0.35f;
        float buttonHeight = buttonWidth * (39f / 102f);
        float buttonX = (vw - buttonWidth) / 2f;
        float sendButtonY = vh * 0.05f;
        sb.draw(sendButton, buttonX, sendButtonY, buttonWidth, buttonHeight);
        sb.end();

        characterManager.render(sb, shapeRenderer);
        stage.draw();
    }

    public void update(float dt) {
        stage.act(dt);
    }

    public void dispose() {
        grid.dispose();
        placeholderQuestion.dispose();
        sendButton.dispose();
        title.dispose();
        characterManager.dispose();
        shapeRenderer.dispose();
        stage.dispose();
    }

    public Stage getStage() {
        return stage;
    }
}

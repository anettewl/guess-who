package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.CharacterManager;

public class SingleplayerView {

    private final Texture grid;
    private final Texture sendButton;
    private final Texture placeholderQuestion;
    private final Texture title;
    private final CharacterManager characterManager;
    private final ShapeRenderer shapeRenderer;

    private final Stage stage;
    private final SpriteBatch sb;

    private HelpButtonView helpButtonView;

    private PauseButtonView pauseButtonView;



    public SingleplayerView() {

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        grid = new Texture("GameFeatures/GridView.png");
        title = new Texture("SubTitles/WhatIsYourQuestion_.png");
        placeholderQuestion = new Texture("GameFeatures/PlaceholderQuestion.png");
        sendButton = new Texture("Buttons/Send.png");
        characterManager = new CharacterManager(false);
        shapeRenderer = new ShapeRenderer();
        helpButtonView = new HelpButtonView();
        pauseButtonView = new PauseButtonView(GuessWho.WIDTH - 150, GuessWho.HEIGHT - 150);


    }

    public void render() {
        sb.begin();

        helpButtonView.render(sb);
        pauseButtonView.render(sb);



        float gridWidth = GuessWho.WIDTH * 0.90f;
        float gridHeight = GuessWho.HEIGHT * 0.45f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.46f;

        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        float titleWidth = GuessWho.WIDTH * 0.55f;
        float titleHeight = titleWidth * (10f / 100f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = gridY - titleHeight - 60f;

        sb.draw(title, titleX, titleY, titleWidth, titleHeight);


        float placeholderQuestionWidth = GuessWho.WIDTH * 0.85f;
        float placeholderQuestionHeight = placeholderQuestionWidth * (224f / 360f);
        float placeholderQuestionX = (GuessWho.WIDTH - placeholderQuestionWidth) / 2f;
        float placeholderQuestionY = titleY - placeholderQuestionHeight - 20f;

        sb.draw(placeholderQuestion, placeholderQuestionX, placeholderQuestionY, placeholderQuestionWidth, placeholderQuestionHeight);


        float buttonWidth = GuessWho.WIDTH * 0.35f;
        float buttonHeight = buttonWidth * (39f / 102f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float sendButtonY = GuessWho.HEIGHT * 0.05f;

        sb.draw(sendButton, buttonX, sendButtonY, buttonWidth, buttonHeight);

        sb.end();

        characterManager.render(sb, shapeRenderer);
    }

    public void dispose() {
        grid.dispose();
        placeholderQuestion.dispose();
        sendButton.dispose();
        title.dispose();
        characterManager.dispose();
        shapeRenderer.dispose();
    }

    

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public PauseButtonView getPauseButtonView() {
        return pauseButtonView;
    }
}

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


public class MultiPlayerView {

    private final Texture sendButton;

    private final Texture noButton;

    private final Texture grid;

    private final Texture title;
    private final Texture yesButton;
    private final Texture typeField;
    private final CharacterManager characterManager;
    private final ShapeRenderer shapeRenderer;

    private final Stage stage;
    private final SpriteBatch sb;

    private HelpButtonView helpButtonView;

    private PauseButtonView pauseButtonView;

    private Role role;


    public enum Role {
        SENDER,
        RECEIVER
    }

    public MultiPlayerView(Role role) {
        this.role = role;

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);


        grid = new Texture("GameFeatures/GridView.png");
        title = new Texture("SubTitles/TypeYourQuestion.png");
        sendButton = new Texture("Buttons/Send.png");
        noButton = new Texture("Buttons/NoButton.png");
        yesButton = new Texture("Buttons/YesButton.png");
        typeField = new Texture("GameFeatures/TypeField.png");
        characterManager = new CharacterManager(true);
        shapeRenderer = new ShapeRenderer();
        helpButtonView = new HelpButtonView();
        pauseButtonView = new PauseButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
    }

    public void render() {
        sb.begin();

        helpButtonView.render(sb);
        pauseButtonView.render(sb);

        float gridWidth = GuessWho.WIDTH * 0.90f;
        float gridHeight = GuessWho.HEIGHT * 0.45f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.30f;

        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        if (role == Role.SENDER) {
            float titleWidth = GuessWho.WIDTH * 0.55f;
            float titleHeight = titleWidth * 0.10f;
            float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
            float titleY = gridY - titleHeight - 100f;

            sb.draw(title, titleX, titleY, titleWidth, titleHeight);

            float typeFieldWidth = GuessWho.WIDTH * 0.85f;
            float typeFieldHeight = typeFieldWidth * (10f / 50f);
            float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
            float typeFieldY = titleY - typeFieldHeight - 80f;

            sb.draw(typeField, typeFieldX, typeFieldY, typeFieldWidth, typeFieldHeight);

            float sendButtonWidth = GuessWho.WIDTH * 0.35f;
            float sendButtonHeight = sendButtonWidth * (39f / 102f);
            float sendButtonX = (GuessWho.WIDTH - sendButtonWidth) / 2f;
            float sendButtonY = GuessWho.HEIGHT * 0.03f;

            sb.draw(sendButton, sendButtonX, sendButtonY, sendButtonWidth, sendButtonHeight);

        } else if (role == Role.RECEIVER) {
            float typeFieldWidth = GuessWho.WIDTH * 0.85f;
            float typeFieldHeight = typeFieldWidth * (10f / 60f);
            float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
            float typeFieldY = gridY - typeFieldHeight - 100f;

            sb.draw(typeField, typeFieldX, typeFieldY, typeFieldWidth, typeFieldHeight);

            float buttonWidth = GuessWho.WIDTH * 0.40f;
            float buttonHeight = buttonWidth * (39f / 92f);
            float spacing = GuessWho.WIDTH * 0.05f;

            float yesButtonX = (GuessWho.WIDTH / 2f) - buttonWidth - (spacing / 2f);
            float noButtonX = (GuessWho.WIDTH / 2f) + (spacing / 2f);
            float buttonY = GuessWho.HEIGHT * 0.08f;

            sb.draw(yesButton, yesButtonX, buttonY, buttonWidth, buttonHeight);
            sb.draw(noButton, noButtonX, buttonY, buttonWidth, buttonHeight);
        }

        sb.end();

        characterManager.render(sb, shapeRenderer);
    }




    public void dispose() {
        grid.dispose();
        sendButton.dispose();
        title.dispose();
        yesButton.dispose();
        noButton.dispose();
        typeField.dispose();
        characterManager.dispose();
        shapeRenderer.dispose();
        stage.dispose();
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public PauseButtonView getPauseButtonView() {
        return pauseButtonView;
    }
}

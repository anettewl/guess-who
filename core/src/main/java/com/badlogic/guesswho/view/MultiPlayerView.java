package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.Character;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.utils.FontUtils;


public class MultiPlayerView {

    private final Texture sendButton;

    private final Texture noButton;

    private final Texture grid;

    private final Texture title;
    private final Texture yesButton;
    private final Texture typeField;

    private final Texture guessUpTexture;
    private final Texture guessDownTexture;
    private final TextButton guessButton;
    private final BitmapFont font;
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

    public MultiPlayerView(Role role, String gamePin) {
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
        characterManager = new CharacterManager(true, gamePin);
        shapeRenderer = new ShapeRenderer();
        helpButtonView = new HelpButtonView();
        pauseButtonView = new PauseButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 50);

        // Guess button setup
        guessUpTexture   = new Texture(Gdx.files.internal("Buttons/GuessCharacter.png"));
        guessDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/GuessCharacter.png"));
        Drawable guessUpDrawable   = new TextureRegionDrawable(new TextureRegion(guessUpTexture));
        Drawable guessDownDrawable = new TextureRegionDrawable(new TextureRegion(guessDownTexture));


        TextButton.TextButtonStyle guessStyle = new TextButton.TextButtonStyle();
        guessStyle.font = font;
        guessStyle.up   = guessUpDrawable;
        guessStyle.down = guessDownDrawable;

        float guessButtonWidth = GuessWho.WIDTH * 0.40f;
        float guessButtonHeight = guessButtonWidth * (39f / 92f);
        float guessButtonX = (GuessWho.WIDTH - guessButtonWidth) * 6f / 7f;
        float guessButtonY =  GuessWho.HEIGHT * 0.12f;

        guessButton = new TextButton("", guessStyle);
        guessButton.setSize(guessButtonWidth, guessButtonHeight);
        guessButton.setPosition(guessButtonX, guessButtonY);

        stage.addActor(guessButton);
        characterManager.setBottomCharacterCard(GuessWho.instance.getChosenCharacter());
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
            float scaleFactor = 0.9f;
            float offsetY = -130f;

            float titleWidth = GuessWho.WIDTH * 0.50f * scaleFactor;
            float titleHeight = titleWidth * 0.10f;
            float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
            float titleY = GuessWho.HEIGHT - titleHeight - 50f + offsetY;;

            sb.draw(title, titleX, titleY, titleWidth, titleHeight);

            float typeFieldWidth = GuessWho.WIDTH * 0.75f * scaleFactor;
            float typeFieldHeight = typeFieldWidth * (10f / 50f);
            float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
            float typeFieldY = titleY - typeFieldHeight - 30f;

            sb.draw(typeField, typeFieldX, typeFieldY, typeFieldWidth, typeFieldHeight);

            float sendButtonWidth = GuessWho.WIDTH * 0.30f * scaleFactor;
            float sendButtonHeight = sendButtonWidth * (39f / 102f);
            float sendButtonX = (GuessWho.WIDTH - sendButtonWidth) / 2f;
            float sendButtonY = typeFieldY - sendButtonHeight - 30f;

            sb.draw(sendButton, sendButtonX, sendButtonY, sendButtonWidth, sendButtonHeight);


        } else if (role == Role.RECEIVER) {
            float scaleFactor = 0.9f;

            float typeFieldWidth = GuessWho.WIDTH * 0.85f * scaleFactor;
            float typeFieldHeight = typeFieldWidth * (10f / 60f);
            float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
            float typeFieldY = GuessWho.HEIGHT - typeFieldHeight - 180f;

            sb.draw(typeField, typeFieldX, typeFieldY, typeFieldWidth, typeFieldHeight);

            float buttonWidth = GuessWho.WIDTH * 0.40f * scaleFactor;
            float buttonHeight = buttonWidth * (39f / 92f);
            float spacing = GuessWho.WIDTH * 0.05f * scaleFactor;

            float yesButtonX = (GuessWho.WIDTH / 2f) - buttonWidth - (spacing / 2f);
            float noButtonX = (GuessWho.WIDTH / 2f) + (spacing / 2f);
            float buttonY = typeFieldY - buttonHeight - 60f;

            sb.draw(yesButton, yesButtonX, buttonY, buttonWidth, buttonHeight);
            sb.draw(noButton, noButtonX, buttonY, buttonWidth, buttonHeight);

        }

        sb.end();
        stage.draw();

        characterManager.render(sb, shapeRenderer);
        if (Gdx.input.justTouched()) {
            float inputX = Gdx.input.getX();
            float inputY = Gdx.graphics.getHeight() - Gdx.input.getY(); // flip Y-axis

            for (CharacterCard card : characterManager.getCharacterCards()) {
                float cardX = card.getX();
                float cardY = card.getY();
                float width = 176;
                float height = 180;

                if (inputX >= cardX && inputX <= cardX + width &&
                    inputY >= cardY && inputY <= cardY + height) {
                    card.toggleCrossedOut();
                    break;
                }
            }
        }
    }




    public void dispose() {
        grid.dispose();
        sendButton.dispose();
        title.dispose();
        yesButton.dispose();
        noButton.dispose();
        guessUpTexture.dispose();
        guessDownTexture.dispose();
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

    public TextButton getGuessButton() {
        return guessButton;
    }

}

package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.utils.ButtonUtils;
import com.badlogic.guesswho.utils.FontUtils;
import com.badlogic.guesswho.utils.TypeFieldUtils;


public class MultiPlayerView {

    private final ImageButton sendButton;
    private final ImageButton yesButton;
    private final ImageButton noButton;

    private final ImageButton turnDoneButton;

    private final Texture grid;
    private final Texture title;
    private final Texture typeField;

    //private final ImageButton guessUpTexture;
    //private final ImageButton guessDownTexture;
    private final ImageButton guessButton;
    private final BitmapFont font;
    private final CharacterManager characterManager;
    private final ShapeRenderer shapeRenderer;

    private final Stage stage;
    private final SpriteBatch sb;

    private HelpButtonView helpButtonView;

    private QuitButtonView quitButtonView;

    private Role role;

    private final FirebaseInterface FBI = GuessWho.instance.FBI;

    private TextField textField;

    private TextField questionFieldTextField;

    private final PopUpView popUpView;

    private String cachedAnswer = null;

    public enum Role { //brukes dette????
        SENDER,
        RECEIVER
    }

    public MultiPlayerView(Role role, String gamePin) {
        //this.role = role;

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);


        grid = new Texture("GameFeatures/GridView.png");
        title = new Texture("SubTitles/TypeYourQuestion.png");
        sendButton = ButtonUtils.createImageButton("Buttons/Send.png", "ButtonsClicked/Send.png");
        yesButton = ButtonUtils.createImageButton("Buttons/YesButton.png", "ButtonsClicked/YesButton.png");
        noButton = ButtonUtils.createImageButton("Buttons/NoButton.png", "ButtonsClicked/NoButton.png");
        turnDoneButton = ButtonUtils.createImageButton("Buttons/TurnDone.png", "ButtonsClicked/TurnDone.png");
        guessButton = ButtonUtils.createImageButton("Buttons/GuessCharacter.png", "ButtonsClicked/GuessCharacter.png");
        typeField = new Texture("GameFeatures/TypeField.png");
        characterManager = new CharacterManager(true, gamePin);
        shapeRenderer = new ShapeRenderer();
        helpButtonView = new HelpButtonView();
        quitButtonView = new QuitButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        popUpView = new PopUpView();
        popUpView.addToStage(stage);

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 50);
/*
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

         */

        //setupGuessButton();
       //stage.addActor(guessButton);

        characterManager.setBottomCharacterCard(GuessWho.instance.getChosenCharacter());
    }
    /*
    private void setupGuessButton() {
        //Drawable guessUpDrawable = new TextureRegionDrawable(new TextureRegion(guessUpTexture));
        //Drawable guessDownDrawable = new TextureRegionDrawable(new TextureRegion(guessDownTexture));

        TextButton.TextButtonStyle guessStyle = new TextButton.TextButtonStyle();
        guessStyle.font = font;
        guessStyle.up = guessUpDrawable;
        guessStyle.down = guessDownDrawable;



        float guessButtonWidth = GuessWho.WIDTH * 0.40f;
        float guessButtonHeight = guessButtonWidth * (39f / 92f);
        float guessButtonX = (GuessWho.WIDTH - guessButtonWidth) * 6f / 7f;
        float guessButtonY = GuessWho.HEIGHT * 0.12f;

        //guessButton = new TextButton("", guessStyle);
        guessButton.setSize(guessButtonWidth, guessButtonHeight);
        guessButton.setPosition(guessButtonX, guessButtonY);
    }
    */


    private void receiverUI() {
        float scaleFactor = 0.9f;

        float typeFieldWidth = GuessWho.WIDTH * 0.85f * scaleFactor;
        float typeFieldHeight = typeFieldWidth * (10f / 60f);
        float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
        float typeFieldY = GuessWho.HEIGHT - typeFieldHeight - 180f;

        if (questionFieldTextField == null) {
            questionFieldTextField = TypeFieldUtils.createStyledTextField("Wait for question...", font, typeField, typeFieldWidth, typeFieldHeight, typeFieldX, typeFieldY);
            questionFieldTextField.setDisabled(true);
        }

        float buttonWidth = GuessWho.WIDTH * 0.40f * scaleFactor;
        float buttonHeight = buttonWidth * (39f / 92f);
        float spacing = GuessWho.WIDTH * 0.05f * scaleFactor;

        float yesButtonX = (GuessWho.WIDTH / 2f) - buttonWidth - (spacing / 2f);
        float noButtonX = (GuessWho.WIDTH / 2f) + (spacing / 2f);
        float buttonY = typeFieldY - buttonHeight - 60f;

        yesButton.setSize(buttonWidth, buttonHeight);
        yesButton.setPosition(yesButtonX, buttonY);

        noButton.setSize(buttonWidth, buttonHeight);
        noButton.setPosition(noButtonX, buttonY);
    }

    private void senderUI() {
        float scaleFactor = 0.9f;

        float typeFieldWidth = GuessWho.WIDTH * 0.75f * scaleFactor;
        float typeFieldHeight = typeFieldWidth * (10f / 50f);
        float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
        float typeFieldY = GuessWho.HEIGHT - typeFieldHeight - 250f;

        if (textField == null) {
            textField = TypeFieldUtils.createStyledTextField("Type your question...", font, typeField, typeFieldWidth, typeFieldHeight, typeFieldX, typeFieldY);
        }

        float sendButtonWidth = GuessWho.WIDTH * 0.30f * scaleFactor;
        float sendButtonHeight = sendButtonWidth * (39f / 102f);
        float sendButtonX = (GuessWho.WIDTH - sendButtonWidth) / 1.3f;
        float sendButtonY = typeFieldY - sendButtonHeight - 30f;

        sendButton.setSize(sendButtonWidth, sendButtonHeight);
        sendButton.setPosition(sendButtonX, sendButtonY);

        float doneWithTurnButtonWidth = GuessWho.WIDTH * 0.40f * scaleFactor;
        float doneWithTurnButtonHeight = doneWithTurnButtonWidth * (39f / 102f);
        float doneWithTurnButtonX = (GuessWho.WIDTH - doneWithTurnButtonWidth) / 10f;
        float doneWithTurnButtonY = typeFieldY - doneWithTurnButtonHeight - 12f; //30f

        turnDoneButton.setSize(doneWithTurnButtonWidth, doneWithTurnButtonHeight);
        turnDoneButton.setPosition(doneWithTurnButtonX, doneWithTurnButtonY);

    }



    public void render() {
        sb.begin();

        float scaleFactor = 0.9f;
        float offsetY = -130f;

        helpButtonView.render(sb);
        quitButtonView.render(sb);

        float gridWidth = GuessWho.WIDTH * 0.90f;
        float gridHeight = GuessWho.HEIGHT * 0.45f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.30f;

        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        float guessButtonWidth = GuessWho.WIDTH * 0.40f;
        float guessButtonHeight = guessButtonWidth * (39f / 92f);
        float guessButtonX = (GuessWho.WIDTH - guessButtonWidth) * 6f / 7f;
        float guessButtonY = GuessWho.HEIGHT * 0.12f;

        //guessButton = new TextButton("", guessStyle);
        guessButton.setSize(guessButtonWidth, guessButtonHeight);
        guessButton.setPosition(guessButtonX, guessButtonY);
        if (guessButton.getStage() == null) {
            stage.addActor(guessButton);
        }

        if (role == Role.SENDER) {

            float titleWidth = GuessWho.WIDTH * 0.50f * scaleFactor;
            float titleHeight = titleWidth * 0.10f;
            float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
            float titleY = GuessWho.HEIGHT - titleHeight - 50f + offsetY;;
            sb.draw(title, titleX, titleY, titleWidth, titleHeight);


            if (textField == null) { //hva skjer her??
                senderUI();
            }


            if (textField != null && textField.getStage() == null) { //hva skjer her???
                stage.addActor(textField);
                stage.addActor(sendButton);
                stage.addActor(turnDoneButton);
            }



        } else if (role == Role.RECEIVER) {

            //litt usikker på hva som skal skje inni her - DOBBELTSJEKK

            receiverUI();

            // 🔄 Always add to stage if not already there
            if (questionFieldTextField.getStage() == null) {
                stage.addActor(questionFieldTextField);
            }

            if (yesButton.getStage() == null) {
                stage.addActor(yesButton);
            }

            if (noButton.getStage() == null) {
                stage.addActor(noButton);
            }

        }

        sb.end();
        //stage.draw();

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
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }


    public void dispose() {
        grid.dispose();
        title.dispose();
        //guessUpTexture.dispose();
        //guessDownTexture.dispose();
        typeField.dispose();
        characterManager.dispose();
        shapeRenderer.dispose();
        stage.dispose();


    }

    public Stage getStage() {
        return stage;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public QuitButtonView getQuitButtonView() {
        return quitButtonView;
    }

    public ImageButton getGuessButton() {
        return guessButton;
    }


    public ImageButton getSendButton() {
        return sendButton;
    }

    public String getQuestionText() { //skal vi ikke hente fra databasen??
        return textField != null ? textField.getText() : "";
    }

    public TextField getTextField() {
        return textField;
    }

    public ImageButton getYesButton() {
        return yesButton;
    }

    public ImageButton getNoButton() {
        return noButton;
    }

    public PopUpView getPopUpView() {
        return popUpView;
    }

    public ImageButton getTurnDoneButton() {
        return turnDoneButton;
    }

    public void setReceivedQuestion(String question) {
        if (questionFieldTextField != null) {
            questionFieldTextField.setText(question);
        }
    }

    //Setter text field ikke popup, endre etterpå
    public void setReceivedAnswer(String answer) {
        if (textField != null) {
            textField.setText(answer);
        } else {
            System.out.println("⚠️ Tried to set answer but textField is null!");
        }
    }


    public void setRole(Role role) {
        this.role = role;
        //setupGuessButton();
    }

    public void setUI(Runnable onUiReady){
        stage.clear();
        render();

        if (onUiReady != null) {
            onUiReady.run();
        }
    }

    public void resetTextFields() {
        if (textField != null) {
            stage.getActors().removeValue(textField, true);
            textField = null; // will be recreated in senderUI()
        }

        if (questionFieldTextField != null) {
            stage.getActors().removeValue(questionFieldTextField, true);
            questionFieldTextField = null; // will be recreated in receiverUI()
        }
    }


// når du har turn så skal du få sender

}

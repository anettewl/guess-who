package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.GamePinModel;
import com.badlogic.guesswho.utils.FontUtils;

public class CreateGameView {
    private final Stage stage;

    private final SpriteBatch sb;
    private final Texture logo;
    private final Texture title;

    private final BitmapFont font;
    private final BitmapFont bigBoldFont;
    GamePinModel gamePinModel;
    // CheckBox for shared pin
    private final CheckBox sharedPinCheckBox;

    // Start button + textures
    private final Texture startUpTexture;
    private final Texture startDownTexture;
    private final Texture startDisabledTexture;
    private final TextButton startButton;

    // Game code label
    private final Label gameCodeLabel;

    // Additional textures for checkbox states
    private final Texture checkboxOffTexture;
    private final Texture checkboxOnTexture;

    // Optional error Label
    private Label errorMessageLabel;

    private LeaderboardButtonView leaderboardButtonView;

    private HelpButtonView helpButtonView;

    public CreateGameView() {
        this.leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        this.helpButtonView = new HelpButtonView();

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        // Load resources
        logo  = new Texture("Logo/logo.png");
        title = new Texture("SubTitles/createdGamePin.png");
        font  = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 45);
        bigBoldFont = FontUtils.createFont("fonts/Quicksand-Bold.ttf",100);

        // Load checkbox textures
        checkboxOffTexture = new Texture("Buttons/checkBoxOutlineBlank.png");
        checkboxOnTexture  = new Texture("Buttons/checkBox.png");

        // Build CheckBoxStyle
        CheckBox.CheckBoxStyle cbStyle = new CheckBox.CheckBoxStyle();
        cbStyle.checkboxOff = new TextureRegionDrawable(new TextureRegion(checkboxOffTexture));
        cbStyle.checkboxOn  = new TextureRegionDrawable(new TextureRegion(checkboxOnTexture));
        cbStyle.font        = font;
        cbStyle.fontColor   = Color.BLACK;

        // Increase checkbox size
        cbStyle.checkboxOff.setMinWidth(80);
        cbStyle.checkboxOff.setMinHeight(80);
        cbStyle.checkboxOn.setMinWidth(80);
        cbStyle.checkboxOn.setMinHeight(80);

        // Create the CheckBox
        sharedPinCheckBox = new CheckBox(" I have shared my game pin\n with my friend", cbStyle);
        float cbWidth  = GuessWho.WIDTH;
        float cbHeight = cbWidth * (55f / 295f);
        float cbX = (GuessWho.WIDTH - cbWidth) / 2f;
        float cbY = GuessWho.HEIGHT * 0.355f;
        sharedPinCheckBox.setSize(cbWidth, cbHeight);
        sharedPinCheckBox.setPosition(cbX, cbY);

        // Load start button textures
        startUpTexture = new Texture(Gdx.files.internal("Buttons/startGame.png"));
        startDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/startGame.png"));
        startDisabledTexture = new Texture(Gdx.files.internal("Buttons/startGameGreyedOut.png"));

        // Start button style
        TextButton.TextButtonStyle startStyle = new TextButton.TextButtonStyle();
        startStyle.font = font;
        startStyle.up = new TextureRegionDrawable(new TextureRegion(startUpTexture));
        startStyle.down = new TextureRegionDrawable(new TextureRegion(startDownTexture));
        startStyle.disabled = new TextureRegionDrawable(new TextureRegion(startDisabledTexture));

        // Create the start button
        startButton = new TextButton("", startStyle);
        float buttonWidth  = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.28f;
        startButton.setSize(buttonWidth, buttonHeight);
        startButton.setPosition(buttonX, buttonY);
        startButton.setDisabled(true);  // Initially disabled

        // Create game code label
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = bigBoldFont;
        labelStyle.fontColor = Color.BLACK;


        gameCodeLabel = new Label("Loading...", labelStyle);
        gameCodeLabel.setPosition(GuessWho.WIDTH / 2f, GuessWho.HEIGHT * 0.475f, Align.center);
        gameCodeLabel.setAlignment(Align.center);
        gameCodeLabel.setText(GuessWho.instance.getGamePin());

        // Add actors to stage
        stage.addActor(sharedPinCheckBox);
        stage.addActor(startButton);
        stage.addActor(gameCodeLabel);

    }

    public void enableStartButton(boolean enable) {
        startButton.setDisabled(!enable);
    }

    public void setGameCode(String code) {
        gameCodeLabel.setText(code);
    }

    public void render() {
        // Draw logo/title
        sb.begin();
        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);

        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);

        float titleWidth  = GuessWho.WIDTH * 0.9f;
        float titleHeight = titleWidth * (178f / 1494f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.53f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
        sb.end();

        // Draw the stage
        stage.draw();
        gameCodeLabel.invalidate();
    }

    public void update(float dt) {
        stage.act(dt);
    }

    public CheckBox getSharedPinCheckBox() {
        return sharedPinCheckBox;
    }

    public TextButton getStartButton() {
        return startButton;
    }

    public Stage getStage() {
        return stage;
    }

    public void dispose() {
        logo.dispose();
        title.dispose();
        startUpTexture.dispose();
        startDownTexture.dispose();
        startDisabledTexture.dispose();
        checkboxOffTexture.dispose();
        checkboxOnTexture.dispose();
        font.dispose();
        stage.dispose();
    }


    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }
}

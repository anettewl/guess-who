package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.FontUtils;

public class LoginView {

    private final Stage stage;
    private final SpriteBatch sb;
    private final Texture logo;
    private final Texture title;

    private final BitmapFont font;

    // TextField for username
    private final TextField usernameField;

    // Continue button + textures
    private final Texture continueUpTexture;
    private final Texture continueDownTexture;
    private final TextButton continueButton;

    private LeaderboardButtonView leaderboardButtonView;

    private HelpButtonView helpButtonView;

    // An optional error Label that we can show/hide
    private Label errorMessageLabel;

    public LoginView() {
        this.leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        this.helpButtonView = new HelpButtonView();

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);


        // Load resources
        logo = new Texture("Logo/logo.png");
        title = new Texture("Titles/EnterUsername.png");

        // Create font
        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 55);

        // Build TextField style
        Texture textFieldBg = new Texture("Fields/Username.png");
        Drawable textFieldBgDrawable = new TextureRegionDrawable(new TextureRegion(textFieldBg));

        TextField.TextFieldStyle tfStyle = new TextField.TextFieldStyle();
        tfStyle.font = font;
        tfStyle.fontColor = Color.BLACK;
        tfStyle.background = textFieldBgDrawable;

        // Create username text field
        usernameField = new TextField("", tfStyle);
        usernameField.setMessageText("Enter a username here...");
        usernameField.setAlignment(Align.center);
        usernameField.setMaxLength(16);

        // Position and size the TextField
        float textFieldWidth  = GuessWho.WIDTH * 0.85f;
        float textFieldHeight = textFieldWidth * (55f / 295f);
        float textFieldX = (GuessWho.WIDTH - textFieldWidth) / 2f;
        float textFieldY = GuessWho.HEIGHT * 0.38f;
        usernameField.setSize(textFieldWidth, textFieldHeight);
        usernameField.setPosition(textFieldX, textFieldY);

        // Continue button textures
        continueUpTexture   = new Texture(Gdx.files.internal("Buttons/Continue.png"));
        continueDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/ContinueClicked.png"));
        Drawable continueUpDrawable   = new TextureRegionDrawable(new TextureRegion(continueUpTexture));
        Drawable continueDownDrawable = new TextureRegionDrawable(new TextureRegion(continueDownTexture));

        // Continue button style
        TextButton.TextButtonStyle continueStyle = new TextButton.TextButtonStyle();
        continueStyle.font = font;
        continueStyle.up   = continueUpDrawable;
        continueStyle.down = continueDownDrawable;

        // Create the button
        continueButton = new TextButton("", continueStyle);
        float buttonWidth  = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.28f;
        continueButton.setSize(buttonWidth, buttonHeight);
        continueButton.setPosition(buttonX, buttonY);

        // Add actors to stage
        stage.addActor(usernameField);
        stage.addActor(continueButton);
    }

    /**
     * Render only the visuals (logo, title, stage with UI).
     */
    public void render() {
        // Draw logo/title with SpriteBatch
        sb.begin();

        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);

        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);

        float titleWidth  = GuessWho.WIDTH * 0.60f;
        float titleHeight = titleWidth * (50f / 270f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.475f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
        sb.end();

        // Draw the stage (username field, button, optional error label)
        stage.draw();
    }

    /**
     * Let the stage update its actors (text field, button, etc.).
     */
    public void update(float dt) {
        stage.act(dt);
    }

    /**
     * Show an error message (in red) below the continue button.
     */
    public void showErrorMessage(String text) {
        // Remove old label if it exists
        if (errorMessageLabel != null) {
            stage.getActors().removeValue(errorMessageLabel, true);
        }

        // Create a new label style with the same font
        Label.LabelStyle errorLabelStyle = new Label.LabelStyle();
        errorLabelStyle.font = font;
        errorLabelStyle.fontColor = Color.RED;

        // Create and position the label
        errorMessageLabel = new Label(text, errorLabelStyle);
        float buttonY = continueButton.getY();
        float buttonHeight = continueButton.getHeight();
        errorMessageLabel.setAlignment(Align.center);
        // Place it just below the button
        float errorX = (GuessWho.WIDTH - errorMessageLabel.getWidth()) / 2f;
        float errorY = buttonY - buttonHeight * 0.7f;
        errorMessageLabel.setPosition(errorX, errorY);

        // Add to stage
        stage.addActor(errorMessageLabel);
    }

    public void hideErrorMessage() {
        if (errorMessageLabel != null) {
            stage.getActors().removeValue(errorMessageLabel, true);
            errorMessageLabel = null;
        }
    }

    /**
     * Dispose of textures, fonts, and stage.
     */
    public void dispose() {
        logo.dispose();
        title.dispose();
        continueUpTexture.dispose();
        continueDownTexture.dispose();
        font.dispose();
        stage.dispose();
    }

    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    // Access to stage/input
    public Stage getStage() {
        return stage;
    }

    // Accessors for the button and text field
    public TextField getUsernameField() {
        return usernameField;
    }

    public TextButton getContinueButton() {
        return continueButton;
    }
}

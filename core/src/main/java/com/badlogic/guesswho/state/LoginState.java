package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.FontUtils;

public class LoginState extends State {

    private final Viewport viewport;
    private final Stage stage;

    private final Texture logo;
    private final Texture title;

    // Use a BitmapFont created from our TTF
    private final BitmapFont font;

    private final TextField usernameField;

    private final Texture continueUpTexture;
    private final Texture continueDownTexture;
    private final TextButton continueButton;

    private Label errorMessageLabel;

    public LoginState(GameStateManager gsm) {
        super(gsm);

        // Set up camera and viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        viewport.apply();
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();

        // Create Stage using viewport
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        // Load resources
        logo = new Texture("Logo/logo.png");
        title = new Texture("Titles/EnterUsername.png");
        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf",55);

        // Build TextField style with new font
        Texture textFieldBg = new Texture("Fields/Username.png");
        Drawable textFieldBgDrawable = new TextureRegionDrawable(new TextureRegion(textFieldBg));

        TextField.TextFieldStyle tfStyle = new TextField.TextFieldStyle();
        tfStyle.font = font;
        tfStyle.fontColor = Color.BLACK;
        tfStyle.background = textFieldBgDrawable;

        usernameField = new TextField("", tfStyle);
        usernameField.setMessageText("Enter a username here...");
        usernameField.setAlignment(1);
        usernameField.setMaxLength(16);

        // Size & position text field
        float textFieldWidth = GuessWho.WIDTH * 0.85f;
        float textFieldHeight = textFieldWidth * (55f / 295f);
        float textFieldX = (GuessWho.WIDTH - textFieldWidth) / 2f;
        float textFieldY = GuessWho.HEIGHT * 0.38f;
        usernameField.setSize(textFieldWidth, textFieldHeight);
        usernameField.setPosition(textFieldX, textFieldY);

        // Size and position continue button
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.28f;

        // React to button press
        continueUpTexture   = new Texture(Gdx.files.internal("Buttons/Continue.png"));
        continueDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/ContinueClicked.png"));
        Drawable continueUpDrawable   = new TextureRegionDrawable(new TextureRegion(continueUpTexture));
        Drawable continueDownDrawable = new TextureRegionDrawable(new TextureRegion(continueDownTexture));

        TextButton.TextButtonStyle continueStyle = new TextButton.TextButtonStyle();
        continueStyle.font = font;
        continueStyle.up   = continueUpDrawable;
        continueStyle.down = continueDownDrawable;

        continueButton = new TextButton("", continueStyle);
        continueButton.setSize(buttonWidth, buttonHeight);
        continueButton.setPosition(buttonX, buttonY);

        // Handle continue button press with listener
        continueButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String enteredName = usernameField.getText();
                System.out.println("Username: " + enteredName);
                // Check if an error label already exists and remove it
                stage.getActors().removeValue(errorMessageLabel, true);

                // Transition to next state
                if ((enteredName != null && !enteredName.trim().isEmpty())) {
                    gsm.set(new LaunchState(gsm));
                } else {
                    // Create an error message label
                    Label.LabelStyle errorLabelStyle = new Label.LabelStyle();
                    errorLabelStyle.font = font;
                    errorLabelStyle.fontColor = Color.RED;

                    // Set text and position
                    errorMessageLabel = new Label("Please enter a valid username", errorLabelStyle);
                    float errorX = (GuessWho.WIDTH - errorMessageLabel.getWidth()) / 2f;
                    float errorY = buttonY - buttonHeight * 0.7f; // Position just below the button
                    errorMessageLabel.setAlignment(Align.center);
                    errorMessageLabel.setPosition(errorX, errorY);
                    stage.addActor(errorMessageLabel);
                }
            }
        });

        // Add actors to the stage
        stage.addActor(usernameField);
        stage.addActor(continueButton);
    }

    @Override
    public void handleInput() {

    }

    @Override
    public void update(float dt) {
        handleInput();
        stage.act(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(camera.combined);
        sb.begin();

        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);

        float titleWidth = GuessWho.WIDTH * 0.60f;
        float titleHeight = titleWidth * (50f / 270f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.475f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        sb.end();

        // Draw the stage
        stage.draw();
    }

    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();
    }

    @Override
    public void dispose() {
        logo.dispose();
        title.dispose();
        continueUpTexture.dispose();
        continueDownTexture.dispose();
        font.dispose();
        stage.dispose();
    }
}

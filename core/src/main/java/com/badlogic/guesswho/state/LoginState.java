package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class LoginState extends State {

    private final Viewport viewport;
    private final Stage stage;

    // Logo texture
    private final Texture logo;

    private final Texture title;

    // Font used for label, text field, and button
    private final BitmapFont font;

    // TextField for entering the username
    private final TextField usernameField;

    // "Continue" button textures and actor
    private final Texture continueUpTexture;
    private final Texture continueDownTexture;
    private final TextButton continueButton;

    public LoginState(GameStateManager gsm) {
        super(gsm);

        // Set up camera and viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        viewport.apply();
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();

        // Create Stage using the same viewport
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        // Load the logo and title
        logo = new Texture("Logo/logo.png");
        title = new Texture("Titles/EnterUsername.png");

        // Create a font (shared by text field, and button)
        font = new BitmapFont();
        font.getData().setScale(1.5f);

        // Create a TextField for the username
        //    Create background drawables for normal, focused, etc. (optional)
        Texture textFieldBg = new Texture("Fields/Username.png"); // example texture
        Drawable textFieldBgDrawable = new TextureRegionDrawable(new TextureRegion(textFieldBg));

        //    Build the TextFieldStyle
        TextField.TextFieldStyle tfStyle = new TextField.TextFieldStyle();
        tfStyle.font = font;
        tfStyle.fontColor = Color.BLACK; // color of typed text
        tfStyle.background = textFieldBgDrawable; // the background
        // Optionally set a cursor, selection, etc.:
        // tfStyle.cursor = new TextureRegionDrawable(new TextureRegion(new Texture("UI/cursor.png")));
        // tfStyle.selection = ...

        //    Create the actual TextField
        usernameField = new TextField("", tfStyle);
        usernameField.setMessageText("Enter a username here...");
        usernameField.setAlignment(1);
        usernameField.setMaxLength(16);
        // Size & position it
        float textFieldWidth = GuessWho.WIDTH * 0.85f;
        float textFieldHeight = textFieldWidth * (55f / 295f);
        float textFieldX = (GuessWho.WIDTH - textFieldWidth) / 2f;
        float textFieldY = GuessWho.HEIGHT * 0.35f;
        usernameField.setSize(textFieldWidth, textFieldHeight);
        usernameField.setPosition(textFieldX, textFieldY);

        // 7) Create "Continue" button
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f); // maintain aspect ratio
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.23f;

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

        // 8) Add a listener to "Continue" button to switch states or read the username
        continueButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String enteredName = usernameField.getText();
                System.out.println("Username: " + enteredName);
                // TODO: Send to database when ready
                 gsm.set(new LaunchState(gsm));
            }
        });

        // 9) Add actors to the stage
//        stage.addActor(promptLabel);
        stage.addActor(usernameField);
        stage.addActor(continueButton);
    }

    @Override
    public void handleInput() {
        // (Optional) If you want manual input checking, do it here.
        // Typically, Scene2D handles input automatically for TextFields & Buttons.
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
        }
    }

    @Override
    public void update(float dt) {
        handleInput();
        stage.act(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        // 1) Draw the logo with your SpriteBatch
        sb.setProjectionMatrix(camera.combined);
        sb.begin();
        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.5f;
        float titleWidth = GuessWho.WIDTH * 0.45f;
        float titleHeight = titleWidth * (50f / 230f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.47f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
        sb.end();

        // 2) Draw the stage (label, textfield, button)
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

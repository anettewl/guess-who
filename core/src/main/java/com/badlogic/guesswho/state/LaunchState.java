package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class LaunchState extends State {

    private final Viewport viewport;
    private final Stage stage;
    private final Texture logo;
    private final Texture title;

    // Font used for the buttons (if you need text—here we use empty labels)
    private final BitmapFont font;

    // Multiplayer button textures and actor
    private final Texture multiUpTexture;
    private final Texture multiDownTexture;
    private final TextButton multiButton;

    // Singleplayer button textures and actor
    private final Texture singleUpTexture;
    private final Texture singleDownTexture;
    private final TextButton singleButton;

    public LaunchState(GameStateManager gsm) {
        super(gsm);

        // Set up camera and viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        viewport.apply();
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();

        // Load resources
        logo = new Texture("Logo/logo.png");
        title = new Texture("SubTitles/ChooseGamemode.png");

        // Create Stage using the same viewport
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        // Create a font (used by the buttons)
        font = new BitmapFont();
        font.getData().setScale(2f);

        // Dynamic scaling based on viewport size
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f); // Maintain aspect ratio
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float multiY = GuessWho.HEIGHT * 0.38f;
        float singleY = GuessWho.HEIGHT * 0.28f;

        // Set up Multiplayer button textures
        multiUpTexture = new Texture(Gdx.files.internal("Buttons/Multiplayer.png"));
        multiDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/MultiplayerClicked.png"));
        Drawable multiUpDrawable = new TextureRegionDrawable(new TextureRegion(multiUpTexture));
        Drawable multiDownDrawable = new TextureRegionDrawable(new TextureRegion(multiDownTexture));
        TextButton.TextButtonStyle multiStyle = new TextButton.TextButtonStyle();
        multiStyle.font = font;
        multiStyle.up = multiUpDrawable;
        multiStyle.down = multiDownDrawable;
        // Create the Multiplayer button (no label if your texture already includes text)
        multiButton = new TextButton("", multiStyle);
        multiButton.setSize(buttonWidth, buttonHeight);
        multiButton.setPosition(buttonX, multiY);

        // Set up Singleplayer button textures
        singleUpTexture = new Texture(Gdx.files.internal("Buttons/Singleplayer.png"));
        singleDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/SingleplayerClicked.png"));
        Drawable singleUpDrawable = new TextureRegionDrawable(new TextureRegion(singleUpTexture));
        Drawable singleDownDrawable = new TextureRegionDrawable(new TextureRegion(singleDownTexture));
        TextButton.TextButtonStyle singleStyle = new TextButton.TextButtonStyle();
        singleStyle.font = font;
        singleStyle.up = singleUpDrawable;
        singleStyle.down = singleDownDrawable;
        // Create the Singleplayer button (no label)
        singleButton = new TextButton("", singleStyle);
        singleButton.setSize(buttonWidth, buttonHeight);
        singleButton.setPosition(buttonX, singleY);

        // Add both buttons to the Stage
        stage.addActor(multiButton);
        stage.addActor(singleButton);

        // Handle multiplayer button press
        multiButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                // Switch to a new state, e.g., the MultiplayerState
                //TODO: change to correct state when it's ready
                 gsm.set(new LoginState(gsm));
            }
        });

        // Handle multiplayer button press
        singleButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                // Switch to a new state, e.g., the SingleplayerState
                //TODO: change to correct state when it's ready
                gsm.set(new LoginState(gsm));
            }
        });
    }

    @Override
    public void handleInput() {
        // If needed, you can add listeners to the buttons instead of manual input checking.
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
            // Optionally check touch coordinates here if you prefer manual handling.
        }
    }

    @Override
    public void update(float dt) {
        handleInput();
        stage.act(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        // First, draw the logo using the SpriteBatch with dynamic scaling.
        sb.setProjectionMatrix(camera.combined);
        sb.begin();
        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);

        float titleWidth = GuessWho.WIDTH * 0.80f;
        float titleHeight = titleWidth * (81f / 1115f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.48f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        sb.end();

        // Then draw the stage (which contains the buttons).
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
        multiUpTexture.dispose();
        multiDownTexture.dispose();
        singleUpTexture.dispose();
        singleDownTexture.dispose();
        font.dispose();
        stage.dispose();
    }
}

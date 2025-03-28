package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.GameModeView;

public class GameModeState extends State {

    private final Viewport viewport;
    private final GameModeView view;

    public GameModeState(GameStateManager gsm) {
        super(gsm);

        // Set up camera + viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        viewport.apply();
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();

        // Create the View
        view = new GameModeView(viewport);

        // Let the stage handle input events
        Gdx.input.setInputProcessor(view.getStage());

        // Handle multiplayer button press
        view.getMultiButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                //TODO: Switch to startGameState
                gsm.set(new StartGameState(gsm));
            }
        });

        // Handle singleplayer button press
        view.getSingleButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                //TODO: Start single player game
                gsm.set(new SingleplayerState(gsm));
            }
        });
    }

    @Override
    public void handleInput() {
        // If you still need manual input checks:
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
            // Optionally check coordinates
        }
    }

    @Override
    public void update(float dt) {
        handleInput();
        // Update the View’s stage
        view.update(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        // Delegate rendering to the LaunchView
        view.render(sb, viewport);
    }

    public void resize(int width, int height) {
        // Forward resizing to the viewport
        viewport.update(width, height);
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();
    }

    @Override
    public void dispose() {
        // Dispose of the assets stored in the view
        view.dispose();
    }
}

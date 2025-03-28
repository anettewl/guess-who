package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.CreateGameView;

public class CreateGameState extends State{
    private final Viewport viewport;
    private final CreateGameView view;

    public CreateGameState(GameStateManager gsm) {
        super(gsm);

        // Set up camera & viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();

        // Create the view
        view = new CreateGameView(viewport);

        // Set input processor to the stage from the view
        Gdx.input.setInputProcessor(view.getStage());

        // Add a listener to the continue button
        view.getSharedPinCheckBox().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean isChecked = view.getSharedPinCheckBox().isChecked();
                view.enableStartButton(isChecked);  // Enable or disable the start button
            }
        });

        view.getStartButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                //TODO: Connect to game
            }
        });
    }

    public void setGameCode(String code) {
        //TODO: Generate game code
        view.setGameCode(code);
    }

    @Override
    public void handleInput() {
        // No manual checks needed if Scene2D UI handles everything
    }

    @Override
    public void update(float dt) {
        handleInput();
        view.update(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        view.render(sb, viewport);
    }

    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();
    }

    @Override
    public void dispose() {
        view.dispose();
    }
}

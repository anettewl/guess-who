package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.JoinGameView;

public class JoinGameState extends State {

    private final Viewport viewport;
    private final JoinGameView view;

    public JoinGameState(GameStateManager gsm) {
        super(gsm);

        // Set up camera & viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();

        // Create the view
        view = new JoinGameView(viewport);

        // Set input processor to the stage from the view
        Gdx.input.setInputProcessor(view.getStage());

        // Add a listener to the continue button
        view.getJoinButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String gameCode = view.getGameCodeField().getText();
                System.out.println("Game code: " + gameCode);
                // Clear out any old error message
                view.hideErrorMessage();

                if (gameCode != null && !gameCode.trim().isEmpty()) {
                    // If username is valid, go to next state:
                    // TODO: Connect to backend
//                    gsm.set(new GameModeState(gsm));

                } else {
                    // Otherwise show error
                    view.showErrorMessage("The game code you entered\n is not valid");
                }
            }
        });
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

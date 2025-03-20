package com.badlogic.guesswho.state;

import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.EndGameView;

public class EndGameState extends State {
    private final EndGameView endGameView;
    private final Viewport viewport;

    public EndGameState(GameStateManager gsm, boolean isWinner) {
        super(gsm);
        this.endGameView = new EndGameView(isWinner);

        // Set up camera and viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        viewport.apply();
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();
    }

    @Override
    protected void handleInput() {
        // Handle input for buttons here
    }

    @Override
    public void update(float dt) {
        // Any update logic can go here
    }

    @Override
    public void render(SpriteBatch sb) {
        endGameView.render(sb, viewport);
    }

    @Override
    public void dispose() {
        endGameView.dispose();
    }
}

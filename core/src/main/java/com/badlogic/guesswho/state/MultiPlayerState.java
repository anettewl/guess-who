package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.MultiPlayerStateView;
import com.badlogic.guesswho.view.SingleplayerView;

public class MultiPlayerState extends State {

    private final Viewport viewport;

    private final MultiPlayerStateView view;


    public MultiPlayerState(GameStateManager gsm) {
        super(gsm);
        this.view = new MultiPlayerStateView();

        // Set up camera and viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        viewport.apply();
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();
    }

    @Override
    protected void handleInput() {

    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void render(SpriteBatch sb) {
        view.render(sb, viewport);
    }

    @Override
    public void dispose() {
        view.dispose();
    }
}

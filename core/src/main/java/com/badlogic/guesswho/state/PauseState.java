package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.PauseStateView;

public class PauseState extends State {

    private PauseStateView view;

    public PauseState(GameStateManager gsm) {
        super(gsm);
        this.view = new PauseStateView(true);
    }

    @Override
    protected void handleInput() {
        //handle input here
    }

    @Override
    public void update(float dt) {
        handleInput();
    }

    @Override
    public void render(SpriteBatch sb) {
        view.render(sb);
    }

    @Override
    public void dispose() {
        view.dispose();
    }



}

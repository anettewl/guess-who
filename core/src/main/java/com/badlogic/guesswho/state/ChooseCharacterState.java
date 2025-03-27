package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.badlogic.guesswho.view.ChooseCharacterView;


public class ChooseCharacterState extends State {

    private final ChooseCharacterView view;

    public ChooseCharacterState(GameStateManager gsm) {
        super(gsm);
        this.view = new ChooseCharacterView();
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
        view.render();
    }

    @Override
    public void dispose() {
        view.dispose();
    }



}

package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.controller.HowToController;
import com.badlogic.guesswho.view.HowToView;

public class HowToState extends State{

    private final HowToView howToView;

    private final HowToController controller;


    public HowToState(GameStateManager gsm, boolean inGame) {
        super(gsm);
        this.howToView = new HowToView(inGame);
        this.controller = new HowToController(gsm);


        /**
         * Handles the "Home" button press and switches to the LoginState.
         */
        howToView.getHomeButtonView().setClickListener(() -> {
            controller.onHomePressed();
        });

    }

    @Override
    protected void handleInput() {

    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void render(SpriteBatch sb) {
        howToView.render();

    }

    @Override
    public void dispose() {
        howToView.dispose();

    }
}

package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.controller.LeaderBoardController;
import com.badlogic.guesswho.view.LeaderboardView;

public class LeaderboardState extends State{
    private final LeaderboardView view;
    private final LeaderBoardController controller;

    public LeaderboardState(GameStateManager gsm) {
        super(gsm);

        this.view = new LeaderboardView();
        this.controller = new LeaderBoardController(gsm);


        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            controller.onHelpPressed();
        });


         // Handles the "Home" button press and switches to the LoginState.
        view.getHomeButtonView().setClickListener(() -> {
            controller.onHomePressed();
        });
    }

    @Override
    protected void handleInput() {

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

package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.HomeButtonController;
import com.badlogic.guesswho.view.LeaderboardView;

public class LeaderboardState extends State{
    private final LeaderboardView view;
    private final HomeButtonController homeController;
    private final HelpButtonController helpController;

    public LeaderboardState(GameStateManager gsm) {
        super(gsm);

        this.view = new LeaderboardView();
        this.helpController = new HelpButtonController(gsm);
        this.homeController = new HomeButtonController(gsm);


        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed();
        });


         // Handles the "Home" button press and switches to the LoginState.
        view.getHomeButtonView().setClickListener(() -> {
            homeController.onHomePressed();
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

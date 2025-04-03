package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.guesswho.controller.BackButtonController;
import com.badlogic.guesswho.controller.HomeButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.view.HowToView;

public class HowToState extends State{

    private final HowToView howToView;

    private final HomeButtonController controller;
    private final BackButtonController backButtonController;

    private final LeaderboardButtonController leaderboardController;


    public HowToState(GameStateManager gsm, boolean inGame) {
        super(gsm);
        this.howToView = new HowToView(inGame);
        this.controller = new HomeButtonController(gsm);
        this.leaderboardController = new LeaderboardButtonController(gsm);
        this.backButtonController = new BackButtonController(gsm);


        // Handles the "Home" button press and switches to the LoginState.
        howToView.getHomeButtonView().setClickListener(() -> {
            controller.onHomePressed();
        });

        howToView.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardController.onLeaderboardPressed();
        });


        // Handles the "Back" button press and switches to the previous state.
        howToView.getBackButtonView().setClickListener(() -> {
            backButtonController.onBackButtonPressed();
        });

    }

    public Stage getStage() {
        return howToView.getStage();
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

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(howToView.getStage());
    }
}

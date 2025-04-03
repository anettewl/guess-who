package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.HomeButtonController;
import com.badlogic.guesswho.model.LeaderboardManager;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.view.LeaderboardView;

import java.util.List;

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

        GuessWho.instance.FBI.getTopUsers(users -> {
            Gdx.app.postRunnable(() -> {
                view.setTopUsers(users);
                view.setTopThreeUsers(LeaderboardManager.getTopNFrom(users, 3));
            });
        });

        UserModel currentUser = GuessWho.instance.getCurrentUser();
        if (currentUser != null) {
            view.setCurrentUserScore(currentUser.getUsername(), currentUser.getScore());
            System.out.println("score" + currentUser.getScore() + "username" + currentUser.getUsername());
        }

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

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(view.getStage()); // or whatever stage you're using
    }
}

package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.StartGameView;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.controller.HelpButtonController;

public class StartGameState extends State {
    private final StartGameView startGameView;
    private final Texture logo;

    private final LeaderboardButtonController leaderboardButtonController;
    private final HelpButtonController helpButtonController;

    public StartGameState(GameStateManager gsm, LeaderboardButtonController leaderboardButtonController, HelpButtonController helpController) {
        super(gsm);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.startGameView = new StartGameView();
        logo = new Texture("Logo/logo.png");



        // Handles the "Leaderboard" button press and switches to the LeaderboardState.
        startGameView.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardButtonController.onLeaderboardPressed();
        });


        // Handles the "Help" button press and switches to the LoginState.
        startGameView.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed();
        });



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
        startGameView.render();
    }

    @Override
    public void dispose() {
        startGameView.dispose();
        logo.dispose();
    }
}




















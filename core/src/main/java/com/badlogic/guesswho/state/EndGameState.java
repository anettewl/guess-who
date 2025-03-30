package com.badlogic.guesswho.state;

import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.view.EndGameView;

public class EndGameState extends State {
    private final EndGameView endGameView;

    private final LeaderboardButtonController leaderboardButtonController;

    private final HelpButtonController helpButtonController;



    public EndGameState(GameStateManager gsm, boolean isWinner) {
        super(gsm);
        this.endGameView = new EndGameView(isWinner);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);


        // Handles the "Help" button press and switches to the LoginState.
        endGameView.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed();
        });

        // Handles the "Leaderboard" button press and switches to the LeaderboardState.
        endGameView.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardButtonController.onLeaderboardPressed();
        });

    }

    @Override
    protected void handleInput() {
        // Handle input for buttons here
    }

    @Override
    public void update(float dt) {
        handleInput();
    }

    @Override
    public void render(SpriteBatch sb) {
        endGameView.render();
    }

    @Override
    public void dispose() {
        endGameView.dispose();
    }
}

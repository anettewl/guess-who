package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.view.LoginView;
import com.badlogic.guesswho.view.StartGameView;


public class StartGameState extends State {

    private final StartGameView view;

    private final LeaderboardButtonController leaderboardButtonController;

    private final HelpButtonController helpButtonController;


    public StartGameState(GameStateManager gsm) {
        super(gsm);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new StartGameView();

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed();
        });

        // Handles the "Leaderboard" button press and switches to the LeaderboardState.
        view.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardButtonController.onLeaderboardPressed();
        });


        // Let the stage handle input events
        Gdx.input.setInputProcessor(view.getStage());

        // Add button listeners to handle user actions:
        view.getCreateButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                // Handle "Create" button logic here.
                gsm.set(new CreateGameState(gsm));
            }
        });

        view.getJoinButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                // Handle "Join" button logic here.
                // Example: gsm.set(new JoinGameState(gsm));
                gsm.set(new JoinGameState(gsm));
            }
        });
    }

    @Override
    protected void handleInput() {
        // If you had any manual input handling outside of scene2d,
        // you would do it here.
    }

    @Override
    public void update(float dt) {
        // Update logic
        handleInput();

        // Update the stage within the view
        view.update(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        // Delegate all rendering to the view
        view.render();
    }

    @Override
    public void dispose() {
        // Dispose resources in the view
        view.dispose();
    }
}

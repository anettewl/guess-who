package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.view.GameModeView;
import com.badlogic.guesswho.view.LoginView;

public class GameModeState extends State {


    private final GameModeView view;

    private final LeaderboardButtonController leaderboardButtonController;

    private final HelpButtonController helpButtonController;

    public GameModeState(GameStateManager gsm) {
        super(gsm);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new GameModeView();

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

        // Handle multiplayer button press
        view.getMultiButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                //TODO: Switch to startGameState
                gsm.set(new StartGameState(gsm));
            }
        });

        // Handle singleplayer button press
        view.getSingleButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                //TODO: Start single player game
                GuessWho.instance.setPlayer(null);
                gsm.set(new SingleplayerState(gsm));
            }
        });
    }

    @Override
    public void handleInput() {
        // If you still need manual input checks:
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
            // Optionally check coordinates
        }
    }

    @Override
    public void update(float dt) {
        handleInput();
        // Update the View’s stage
        view.update(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        // Delegate rendering to the LaunchView
        view.render();
    }


    @Override
    public void dispose() {
        // Dispose of the assets stored in the view
        view.dispose();
    }

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(view.getStage()); // or whatever stage you're using
    }
}

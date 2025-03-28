package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.PauseButtonController;
import com.badlogic.guesswho.view.SingleplayerView;


public class SingleplayerState extends State {

    private final SingleplayerView view;

    private final HelpButtonController helpController;

    private final PauseButtonController pauseButtonController;

    public SingleplayerState(GameStateManager gsm) {
        super(gsm);
        this.view = new SingleplayerView();
        this.helpController = new HelpButtonController(gsm);
        this.pauseButtonController = new PauseButtonController(gsm);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed();
        });


        // Handles the "Pause" button press and switches to the LoginState.
        view.getPauseButtonView().setClickListener(() -> {
            pauseButtonController.onPausePressed();
        });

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


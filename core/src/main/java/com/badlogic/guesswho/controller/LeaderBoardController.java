package com.badlogic.guesswho.controller;
import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.HowToState;
import com.badlogic.guesswho.state.LoginState;

public class LeaderBoardController {
    private final GameStateManager gsm;

    public LeaderBoardController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    /**
     * Handles the "Home" button press and switches to the LoginState.
     */
    public void onHomePressed() {
        gsm.set(new LoginState(gsm));
    }

    /**
     * Handles the "Help" button press and switches to the HowToState.
     */
    public void onHelpPressed() {
        gsm.set(new HowToState(gsm, false));
    }

}

package com.badlogic.guesswho.controller;

import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.LoginState;

public class HowToController {

    private final GameStateManager gsm;

    public HowToController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    /**
     * Handles the "Home" button press and switches to the LoginState.
     */
    public void onHomePressed() {
        gsm.set(new LoginState(gsm));
    }

}

package com.badlogic.guesswho.controller;

import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.HowToState;

public class HelpButtonController {
    private final GameStateManager gsm;
    public HelpButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    // Handles the "Help" button press and switches to the LoginState.
    public void onHelpPressed() {;
        gsm.push(new HowToState(gsm, false));
    }


}

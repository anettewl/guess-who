package com.badlogic.guesswho.controller;

import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.view.HowToView;

public class BackButtonController {
    private final GameStateManager gsm;

    public BackButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    /**
     * Handles the back button press event.
     */
    public void onBackButtonPressed() {
        if (gsm != null) {
            gsm.pop();
        }
    }
}

package com.badlogic.guesswho.controller;

import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.QuitState;
public class PauseButtonController {
        private final GameStateManager gsm;
        public PauseButtonController(GameStateManager gsm) {
            this.gsm = gsm;
        }

        // Handles the "Pause" button press and switches to the PauseState.
        public void onPausePressed() {
            gsm.push(new QuitState(gsm));
        }
    }



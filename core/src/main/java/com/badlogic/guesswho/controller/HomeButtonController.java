package com.badlogic.guesswho.controller;

import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.LoginState;

public class HomeButtonController {
    private final GameStateManager gsm;

    public HomeButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

   // Handles the "Home" button press and switches to the LoginState.
   public void onHomePressed() {
       gsm.push(new LoginState(gsm));
   }



}

package com.badlogic.guesswho.controller;

import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.LeaderboardState;


public class LeaderboardButtonController {
    private final GameStateManager gsm;

    public LeaderboardButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    /**
     * Handles the "Leaderboard" button press and switches to the LeaderboardState.
     */
    public void onLeaderboardPressed() {
        gsm.push(new LeaderboardState(gsm));
    }

}

package com.badlogic.guesswho.utils;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;

public class ViewUtils {
    public static void drawHomeButton(SpriteBatch sb, Texture homeButton) {
        float homeSize = 56f;
        sb.draw(homeButton, 20, GuessWho.HEIGHT - homeSize - 20, homeSize, homeSize);
    }
}

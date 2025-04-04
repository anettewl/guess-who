package com.badlogic.guesswho.utils;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class ButtonUtils {

    /**
     * Creates a styled TextButton using up/down image textures.
     *
     * @param upPath     path to the normal button texture
     * @param downPath   path to the pressed button texture
     * @return styled TextButton
     */
    public static ImageButton createImageButton(String upPath, String downPath) {
        Texture up = new Texture(upPath);
        Texture down = new Texture(downPath);

        TextureRegionDrawable upDrawable = new TextureRegionDrawable(up);
        TextureRegionDrawable downDrawable = new TextureRegionDrawable(down);

        return new ImageButton(upDrawable, downDrawable);
    }
}

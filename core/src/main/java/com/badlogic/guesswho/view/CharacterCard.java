package com.badlogic.guesswho.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.utils.FontUtils;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.guesswho.model.Character;

public class CharacterCard {
    private Texture characterCard;
    private Character character;

    private static final float WIDTH = 176;
    private static final float HEIGHT = 230;

    private float x, y;
    private BitmapFont font;

    private boolean crossedOut = false;
    private static final Texture crossTexture = new Texture("Characters/Cross.png");

    public CharacterCard(Character character, float y, float x) {
        this.character = character;
        this.characterCard = new Texture(character.getImagePath());
        this.y = y;
        this.x = x;

        font = FontUtils.createFont("fonts/Quicksand-Medium.ttf", 15, Color.BLACK);
        font.getData().setScale(2.3f);
        font.setColor(0f, 0f, 0f, 1f);
    }

    public void render(SpriteBatch sb, ShapeRenderer shapeRenderer) {
        sb.begin();
        sb.draw(characterCard, x, y, WIDTH, HEIGHT - 50);

        if (crossedOut) {
            float crossWidth = WIDTH * 0.8f;
            float crossHeight = crossWidth;
            float crossX = x + (WIDTH - crossWidth) / 2;
            float crossY = y + ((HEIGHT - 50) - crossHeight) / 2;
            sb.draw(crossTexture, crossX, crossY, crossWidth, crossHeight);
        }

        sb.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(x, y - 50, WIDTH, 50);
        shapeRenderer.end();

        sb.begin();
        GlyphLayout layout = new GlyphLayout(font, character.getName());
        float textX = x + (WIDTH - layout.width) / 2;
        float textY = y - 20;
        font.draw(sb, character.getName(), textX, textY);
        sb.end();
    }

    public void dispose() {
        characterCard.dispose();
        font.dispose();
        // crossTexture is static, dispose it only once externally
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void toggleCrossedOut() {
        crossedOut = !crossedOut;
    }

    public float getX() { return x; }
    public float getY() { return y; }
}

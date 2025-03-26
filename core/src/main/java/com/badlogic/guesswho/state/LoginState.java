package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;

public class LoginState extends State {

    private Texture logo;


    protected LoginState(GameStateManager gsm) {
        super(gsm);
        logo = new Texture("logo.png");
    }

    @Override
    protected void handleInput() {

    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void render(SpriteBatch sb) {
        sb.begin();
        sb.draw(logo, (float) GuessWho.WIDTH /2- (float)300/2, 100,300,300);
        sb.end();

    }

    @Override
    public void dispose() {
        logo.dispose();
    }
}

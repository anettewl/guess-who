package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;

public class ChooseCharacterView {

    private final Texture chooseButtonBlurry;
    private final Texture subTitle;
    private final Texture title;

    private final Stage stage;
    private final SpriteBatch sb;
    private HelpButtonView helpButtonView;
    private HomeButtonView homeButtonView;



    public ChooseCharacterView() {

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        title = new Texture("SubTitles/ChooseCharacterTitle.png");
        subTitle = new Texture("SubTitles/ScrollDown.png");
        chooseButtonBlurry = new Texture("Buttons/ChooseBlurry.png");
        homeButtonView = new HomeButtonView(GuessWho.WIDTH - 900, GuessWho.HEIGHT - 140);
        helpButtonView = new HelpButtonView();




    }

    public void render() {
        sb.begin();

        helpButtonView.render(sb);
        homeButtonView.render(sb);

        float titleWidth = GuessWho.WIDTH * 0.95f;
        float titleHeight = GuessWho.HEIGHT * 0.15f;
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.76f;

        sb.draw(title, titleX, titleY, titleWidth, titleHeight);


        float subTitleWidth = GuessWho.WIDTH * 0.5f;
        float subTitleHeight = GuessWho.HEIGHT * 0.1f;
        float subTitleX = (GuessWho.WIDTH - subTitleWidth) / 2f;
        float subTitleY = titleY - subTitleHeight - 30f;

        sb.draw(subTitle, subTitleX, subTitleY, subTitleWidth, subTitleHeight);


        float buttonWidth = GuessWho.WIDTH * 0.5f;
        float buttonHeight = buttonWidth * (39f / 102f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.05f;

        sb.draw(chooseButtonBlurry, buttonX, buttonY, buttonWidth, buttonHeight);

        sb.end();
    }

    public void dispose() {
        title.dispose();
        subTitle.dispose();
        chooseButtonBlurry.dispose();

    }

    public HomeButtonView getHomeButtonView() {
        return homeButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

}

package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class GameModeView {

    private final Stage stage;
    private final SpriteBatch sb;
    private final Texture logo;
    private final Texture title;

    // Font used for the buttons
    private final BitmapFont font;

    // Multiplayer textures and button
    private final Texture multiUpTexture;
    private final Texture multiDownTexture;
    private final TextButton multiButton;

    // Singleplayer textures and button
    private final Texture singleUpTexture;
    private final Texture singleDownTexture;
    private final TextButton singleButton;

    private LeaderboardButtonView leaderboardButtonView;

    private HelpButtonView helpButtonView;

    public GameModeView() {
        this.leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        this.helpButtonView = new HelpButtonView();

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);


        // Load resources
        logo = new Texture("Logo/logo.png");
        title = new Texture("SubTitles/ChooseGamemode.png");

        // Create the font
        font = new BitmapFont();
        font.getData().setScale(2f);

        // Calculate dynamic button sizing
        float buttonWidth  = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f); // maintain aspect ratio
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float multiY  = GuessWho.HEIGHT * 0.38f;
        float singleY = GuessWho.HEIGHT * 0.28f;

        // Multiplayer button
        multiUpTexture   = new Texture(Gdx.files.internal("Buttons/Multiplayer.png"));
        multiDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/MultiplayerClicked.png"));
        Drawable multiUpDrawable   = new TextureRegionDrawable(new TextureRegion(multiUpTexture));
        Drawable multiDownDrawable = new TextureRegionDrawable(new TextureRegion(multiDownTexture));

        TextButton.TextButtonStyle multiStyle = new TextButton.TextButtonStyle();
        multiStyle.font = font;
        multiStyle.up   = multiUpDrawable;
        multiStyle.down = multiDownDrawable;

        multiButton = new TextButton("", multiStyle);
        multiButton.setSize(buttonWidth, buttonHeight);
        multiButton.setPosition(buttonX, multiY);

        // Singleplayer button
        singleUpTexture   = new Texture(Gdx.files.internal("Buttons/Singleplayer.png"));
        singleDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/SingleplayerClicked.png"));
        Drawable singleUpDrawable   = new TextureRegionDrawable(new TextureRegion(singleUpTexture));
        Drawable singleDownDrawable = new TextureRegionDrawable(new TextureRegion(singleDownTexture));

        TextButton.TextButtonStyle singleStyle = new TextButton.TextButtonStyle();
        singleStyle.font = font;
        singleStyle.up   = singleUpDrawable;
        singleStyle.down = singleDownDrawable;

        singleButton = new TextButton("", singleStyle);
        singleButton.setSize(buttonWidth, buttonHeight);
        singleButton.setPosition(buttonX, singleY);

        // Add buttons to the Stage
        stage.addActor(multiButton);
        stage.addActor(singleButton);
    }

    /**
     * Render just the visual part (logo, title, stage).
     */
    public void render() {

        // Draw logo/title with SpriteBatch
        sb.begin();
        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);

        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);

        float titleWidth  = GuessWho.WIDTH * 0.80f;
        float titleHeight = titleWidth * (81f / 1115f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.48f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
        sb.end();

        // Draw the Stage (buttons, etc.)
        stage.draw();
    }

    /**
     * Let the stage process its actors.
     */
    public void update(float dt) {
        stage.act(dt);
    }

    /**
     * Cleanup of assets used in the view.
     */
    public void dispose() {
        logo.dispose();
        title.dispose();
        multiUpTexture.dispose();
        multiDownTexture.dispose();
        singleUpTexture.dispose();
        singleDownTexture.dispose();
        font.dispose();
        stage.dispose();
    }

    // Getters for the stage & buttons:
    public Stage getStage() {
        return stage;
    }

    public TextButton getMultiButton() {
        return multiButton;
    }

    public TextButton getSingleButton() {
        return singleButton;
    }

    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }
}

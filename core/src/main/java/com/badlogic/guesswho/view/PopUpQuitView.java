package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.utils.FontUtils;

public class PopUpQuitView {

    private final Table container;
    private final Image popupImage;
    private final TextButton yesButton;
    private final TextButton noButton;
    private final Label quitMessageLabel;

    private final Stage stage;

    public PopUpQuitView(Stage stage) {
        this.stage = stage;

        // Load popup texture
        Texture popupTexture = new Texture(Gdx.files.internal("GameFeatures/PopUP.png"));
        popupImage = new Image(popupTexture);

        float popupWidth = GuessWho.WIDTH * 0.85f;
        float popupHeight = popupWidth * (popupTexture.getHeight() / (float) popupTexture.getWidth());
        popupImage.setSize(popupWidth, popupHeight);
        popupImage.setPosition((GuessWho.WIDTH - popupWidth) / 2f, (GuessWho.HEIGHT - popupHeight) / 2f);
        popupImage.setVisible(false);

        // Font for both label and buttons
        BitmapFont font = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 50);

        // Label
        Label.LabelStyle labelStyle = new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.valueOf("311B1B"));
        quitMessageLabel = new Label("Are you sure you want to quit?", labelStyle);
        quitMessageLabel.setVisible(false);

        // Buttons
        TextButton.TextButtonStyle yesStyle = new TextButton.TextButtonStyle();
        TextButton.TextButtonStyle noStyle = new TextButton.TextButtonStyle();
        yesStyle.font = font;
        noStyle.font = font;
        yesStyle.up = new TextureRegionDrawable(new TextureRegion(new Texture("Buttons/YesButton.png")));
        yesStyle.down = new TextureRegionDrawable(new TextureRegion(new Texture("ButtonsClicked/YesButton.png")));
        noStyle.up = new TextureRegionDrawable(new TextureRegion(new Texture("Buttons/NoButton.png")));
        noStyle.down = new TextureRegionDrawable(new TextureRegion(new Texture("ButtonsClicked/NoButton.png")));


        yesButton = new TextButton("", yesStyle);
        noButton = new TextButton("", noStyle);

        // Button size and positioning
        float buttonWidth = 350;
        float buttonHeight = 150;
        yesButton.setSize(buttonWidth, buttonHeight);
        noButton.setSize(buttonWidth, buttonHeight);

        //yesButton.setSize(300, 110);
        //noButton.setSize(300, 110);

        yesButton.setVisible(false);
        noButton.setVisible(false);

        float buttonY = popupImage.getY() + 60;
        yesButton.setPosition(popupImage.getX() + 50, popupImage.getY() + 50);
        noButton.setPosition(popupImage.getX() + popupWidth - 400, popupImage.getY() + 50);

        quitMessageLabel.setPosition(
            popupImage.getX() + (popupWidth - quitMessageLabel.getPrefWidth()) / 2f,
            popupImage.getY() + popupHeight - 120
        );

        // Container table (optional, here mostly using absolute positions) FJERNE??
        container = new Table();
        container.setFillParent(false);
        container.setVisible(false);

        // Add all to stage
        stage.addActor(popupImage);
        stage.addActor(yesButton);
        stage.addActor(noButton);
        stage.addActor(quitMessageLabel);
    }

    public void show() {
        popupImage.setVisible(true);
        yesButton.setVisible(true);
        noButton.setVisible(true);
        quitMessageLabel.setVisible(true);
    }

    public void hide() {
        popupImage.setVisible(false);
        yesButton.setVisible(false);
        noButton.setVisible(false);
        quitMessageLabel.setVisible(false);
    }

    public void setYesClickListener(Runnable action) {
        yesButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                hide();
                action.run();
            }
        });
    }

    public void setNoClickListener(Runnable action) { //accepts functional interface
        noButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                hide();
                action.run();
            }
        });
    }

    public void render() {
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    public void dispose() {
        yesButton.remove();
        noButton.remove();
        popupImage.remove();
        quitMessageLabel.remove();

    }


}

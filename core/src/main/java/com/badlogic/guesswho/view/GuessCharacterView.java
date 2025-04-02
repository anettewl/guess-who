package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.Character;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.utils.FontUtils;

public class GuessCharacterView extends ChooseCharacterView{

    private final Texture title;
    private final Texture chooseButtonUpTexture;
    private final Texture chooseButtonDownTexture;
    private final Texture chooseButtonGrayTexture;
    private final Texture scrollBackground;

    private final TextButton chooseButton;
    private final Label subtitleLabel;

    private final Stage stage;
    private final SpriteBatch sb;

    private BackButtonView backButtonView;
    private final HomeButtonView homeButtonView;

    private BitmapFont font;
    private BitmapFont subtitleFont;

    private final Table scrollContainer;

    private final CharacterManager characterManager;

    private Character selectedCharacter = null;
    private Table selectedCardTable = null;

    private final PopUpView popupView;

    public GuessCharacterView(String gamePin) {
        super(gamePin);
        // Stage & SpriteBatch
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        // Textures — changed the Choose button and border images
        title = new Texture("SubTitles/Guess.png");
        chooseButtonUpTexture = new Texture("Buttons/ConfirmGuess.png");
        chooseButtonDownTexture = new Texture("ButtonsClicked/ConfirmGuess.png");
        chooseButtonGrayTexture = new Texture("Buttons/GuessGray.png");
        scrollBackground = new Texture("GameFeatures/PlaceholderQuestion.png");
        characterManager = new CharacterManager(false, gamePin);

        homeButtonView = new HomeButtonView();
        backButtonView = new BackButtonView();

        // Fonts
        font = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 40);
        subtitleFont = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 55);

        // Choose button setup
        Drawable up = new TextureRegionDrawable(new TextureRegion(chooseButtonUpTexture));
        Drawable down = new TextureRegionDrawable(new TextureRegion(chooseButtonDownTexture));
        Drawable gray = new TextureRegionDrawable(new TextureRegion(chooseButtonGrayTexture));
        TextButton.TextButtonStyle chooseStyle = new TextButton.TextButtonStyle();
        chooseStyle.font = font;
        chooseStyle.up = up;
        chooseStyle.down = down;
        chooseStyle.disabled = gray;

        chooseButton = new TextButton("", chooseStyle);
        float buttonWidth = GuessWho.WIDTH * 0.5f;
        float buttonHeight = buttonWidth * (156f / 456f);
        chooseButton.setSize(buttonWidth, buttonHeight);
        chooseButton.setPosition((GuessWho.WIDTH - buttonWidth) / 2f, GuessWho.HEIGHT * 0.05f);
        chooseButton.setDisabled(true);

        stage.addActor(chooseButton);

        // Subtitle label
        Label.LabelStyle subtitleStyle = new Label.LabelStyle(subtitleFont, Color.GRAY);
        subtitleLabel = new Label("Scroll to choose a character:", subtitleStyle);
        subtitleLabel.setAlignment(Align.center);

        float subtitleWidth = GuessWho.WIDTH * 0.9f;
        float subtitleHeight = GuessWho.HEIGHT * 0.08f;
        float titleY = GuessWho.HEIGHT * 0.79f;
        float subtitleY = titleY - subtitleHeight - 30f;

        subtitleLabel.setSize(subtitleWidth, subtitleHeight);
        subtitleLabel.setPosition((GuessWho.WIDTH - subtitleWidth) / 2f, subtitleY);
        stage.addActor(subtitleLabel);

        // Scroll container with character cards
        scrollContainer = createScrollableCharacterList();
        stage.addActor(scrollContainer);

        popupView = new PopUpView();
        popupView.addToStage(stage);
    }

    private Table createScrollableCharacterList() {
        Table content = new Table();
        content.top().center().pad(33);

        for (Character character : characterManager.getAllCharacters()) {
            Table cardTable = createCharacterCardTable(character);
            content.add(cardTable).padBottom(30).row();
        }

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setFadeScrollBars(false);

        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        scrollStyle.background = new TextureRegionDrawable(new TextureRegion(scrollBackground));
        scrollPane.setStyle(scrollStyle);

        Table container = new Table();

        float width = GuessWho.WIDTH * 0.6f;
        float height = width * 2f;
        float titleY = GuessWho.HEIGHT * 0.81f;
        float subtitleHeight = GuessWho.HEIGHT * 0.08f;
        float y = titleY - subtitleHeight - height - 60f;

        container.setBounds((GuessWho.WIDTH - width) / 2f, y, width, height);
        container.add(scrollPane).expand().fill();

        return container;
    }

    private Table createCharacterCardTable(Character character) {
        Texture characterTexture = new Texture(Gdx.files.internal(character.getImagePath()));
        Image characterImage = new Image(new TextureRegionDrawable(new TextureRegion(characterTexture)));

        float cardWidth = GuessWho.WIDTH * 0.53f;
        float cardHeight = cardWidth * 180 / 176;
        characterImage.setSize(cardWidth, cardHeight);

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.BLACK);
        Label nameLabel = new Label(character.getName(), labelStyle);
        nameLabel.setAlignment(Align.center);

        Table cardTable = new Table();
        cardTable.add(characterImage).width(cardWidth).height(cardHeight).row();
        cardTable.add(nameLabel).padTop(10).width(cardWidth).row();

        cardTable.setBackground((Drawable) null);

        cardTable.addListener(new com.badlogic.gdx.scenes.scene2d.InputListener() {
            @Override
            public boolean touchDown(com.badlogic.gdx.scenes.scene2d.InputEvent event, float x, float y, int pointer, int button) {
                if (selectedCharacter == character) {
                    selectedCharacter = null;
                    selectedCardTable.setBackground((Drawable) null);
                    selectedCardTable = null;
                    enableButton(false);
                } else {
                    if (selectedCardTable != null) {
                        selectedCardTable.setBackground((Drawable) null);
                    }
                    selectedCharacter = character;
                    selectedCardTable = cardTable;

                    Texture borderTexture = new Texture("Characters/GuessBorder.png");
                    TextureRegion borderRegion = new TextureRegion(borderTexture);
                    TextureRegionDrawable borderDrawable = new TextureRegionDrawable(borderRegion);
                    borderDrawable.setLeftWidth(20);
                    borderDrawable.setRightWidth(20);
                    borderDrawable.setTopHeight(20);
                    borderDrawable.setBottomHeight(5);
                    cardTable.setBackground(borderDrawable);

                    enableButton(true);
                }
                return true;
            }
        });

        return cardTable;
    }

    @Override
    public void render() {
        sb.begin();
        backButtonView.render(sb);
        homeButtonView.render(sb);

        float titleWidth = GuessWho.WIDTH * 0.85f;
        float titleHeight = GuessWho.HEIGHT * 0.065f;
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.77f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        sb.end();

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void enableButton(boolean enable) {
        chooseButton.setDisabled(!enable);
    }

    @Override
    public Character getSelectedCharacter() {
        return selectedCharacter;
    }

    @Override
    public void dispose() {
        title.dispose();
        chooseButtonUpTexture.dispose();
        chooseButtonDownTexture.dispose();
        chooseButtonGrayTexture.dispose();
        scrollBackground.dispose();
        font.dispose();
        subtitleFont.dispose();
        characterManager.dispose();
        stage.dispose();
    }

    @Override
    public HomeButtonView getHomeButtonView() {
        return homeButtonView;
    }

    @Override
    public Stage getStage() {
        return stage;
    }

    @Override
    public TextButton getButton() {
        return chooseButton;
    }

    public BackButtonView getBackButtonView() {
        return backButtonView;
    }

    public PopUpView getPopupView() {
        return popupView;
    }
}

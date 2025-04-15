package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.view.MultiPlayerView.Role;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.view.MultiPlayerView;
import com.badlogic.guesswho.view.PopUpQuitView;

public class MultiPlayerState extends State {

    private final MultiPlayerView view;

    private Role playerRole;

    private final HelpButtonController helpController;

    private final boolean SendQuestion;

    private final PopUpQuitView quitPopup;
    private final Stage quitPopupStage;

    private final FirebaseInterface FBI = GuessWho.instance.FBI;

    private final String gamePin; //ADDED NOW

    private boolean turnListenerInitialized = false;

    private ChangeListener sendListener;
    private ChangeListener yesListener;
    private ChangeListener noListener;
    private ChangeListener turnDoneListener;


    public MultiPlayerState(GameStateManager gsm, boolean SendQuestion, String gamePin) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        System.out.println("sendQuestion: " + this.SendQuestion);
        this.gamePin = gamePin; //ADDED THIS NOW

        this.playerRole = SendQuestion ? Role.SENDER : Role.RECEIVER;
        this.view = new MultiPlayerView(playerRole, gamePin);

        //attachListenersForCurrentRole();


        if (playerRole == Role.RECEIVER) {
            //yesButtonListener();
            //noButtonListener();
            //questionListener(gamePin);
        }

        if (playerRole == Role.SENDER) {
            //sendButtonListener();
            //answerListener(gamePin);
            //addTurnDoneButtonListener();
            //turnChangeDoneListener();
        }



        this.helpController = new HelpButtonController(gsm);
        this.quitPopupStage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT));
        this.quitPopup = new PopUpQuitView(quitPopupStage);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed();
        });

        // Handles the "Quit" button press and switches to the LoginState.
        view.getQuitButtonView().setClickListener(() -> {
            quitPopup.setYesClickListener(() -> {
                GuessWho.instance.FBI.terminateGame(gamePin);
                gsm.set(new GameModeState(gsm));  // Return to menu
            });

            quitPopup.setNoClickListener(() -> {
                quitPopup.hide();
                Gdx.input.setInputProcessor(view.getStage());
            });

            quitPopup.show();
            Gdx.input.setInputProcessor(quitPopupStage);
        });

        view.getGuessButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (GuessWho.instance.getPlayer().equals("1")) {
                    GuessWho.instance.FBI.getChosenCharacter("2", gamePin, opponentsCharacter -> {
                        Gdx.app.postRunnable(() -> {
                            System.out.println("Player2"+opponentsCharacter);
                            gsm.push(new GuessCharacterState(gsm, gamePin, opponentsCharacter));
                        });
                    });
                } else if (GuessWho.instance.getPlayer().equals("2")) {
                    GuessWho.instance.FBI.getChosenCharacter("1", gamePin, opponentsCharacter -> {
                        Gdx.app.postRunnable(() -> {
                            System.out.println("Player1"+opponentsCharacter);
                            gsm.push(new GuessCharacterState(gsm, gamePin, opponentsCharacter));
                        });
                    });
                } else {
                    System.out.println("Something went wrong");
                }

            }
        });

        //turnDoneButtonListener();
        System.out.println("current role before turnchange" + playerRole);
        turnChangeDoneListener();
        System.out.println("current role after turnchange" + playerRole);
        //initTurnChangeListenerOnce();

    }
    /*
    private void initTurnChangeListenerOnce() {
        if (turnListenerInitialized) return;
        turnChangeDoneListener();
        turnListenerInitialized = true;
    }

     */

    //LOGIKK incoming
/*
    private void sendButtonListener() {
        // create question
        view.getSendButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createQuestion(view.getQuestionText(), gamePin);
                System.out.println("Question sent: " + view.getQuestionText());
            }
        });
    }

 */

    private void addSendButtonListener() {
        sendListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createQuestion(view.getQuestionText(), gamePin);
                System.out.println("Question sent: " + view.getQuestionText());
            }
        };
        view.getSendButton().addListener(sendListener);
    }

    // Gets senders question from FB
    private void questionListener(String gamePin) {
        FBI.readQuestion(gamePin, question -> {
            System.out.println("Question received from firebase: " + question);
            view.setReceivedQuestion(question);
        });
    }
/*
    private void turnDoneButtonListener() {
        //switch the roles - senders turn is over
        //the only place turns shall be switched
        //should use the toggleturn function
        view.getTurnDoneButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor){
                System.out.println("Turn done button pressed");

                //initTurnChangeListenerOnce();
                FBI.toggleTurnFB(gamePin);
                //set new role here??
                System.out.println("kom meg hit");
                //view.setUI();
                //System.out.println("kom meg til UI");
                //attachListenersForCurrentRole();
            }
        });

    }

 */

    private void addTurnDoneButtonListener() {
        turnDoneListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                System.out.println("Turn done button pressed");
                FBI.clearQA(gamePin);
                FBI.toggleTurnFB(gamePin);
            }
        };
        view.getTurnDoneButton().addListener(turnDoneListener);
    }



    private void turnChangeDoneListener() {
        FBI.listenForTurnChange(gamePin, firebaseTurn -> {
            System.out.println("Turn button has been pressed, current players turn: " + firebaseTurn);

            String localPlayerId = GuessWho.instance.getPlayer(); // "1" or "2"
            String localPlayerKey = "Player" + localPlayerId;

            Role newRole = firebaseTurn.equals(localPlayerKey) ? Role.SENDER : Role.RECEIVER;

            // Update player role in the state and view
            this.playerRole = newRole;
            view.setRole(newRole);

            System.out.println("Local player " + localPlayerKey + " is now " + newRole);

            clearAllRoleSpecificListeners();
            System.out.println("Listeners cleared");


            Gdx.app.postRunnable(() -> {
                view.resetTextFields();
                view.setUI(() -> {
                    attachListenersForCurrentRole(); // ✅ Now safely runs *after* UI is rendered
                    System.out.println("✅ Listeners attached (inside setUI)");
                });
            });

            //view.setUI();
            //attachListenersForCurrentRole();
            //System.out.println("Listeners attached AGAIN");


        });
    }

/*
    private void attachListenersForCurrentRole() {
        if (playerRole == Role.SENDER) {
            sendButtonListener();
            answerListener(gamePin);
            turnDoneButtonListener();

        } else {
            yesButtonListener();
            noButtonListener();
            questionListener(gamePin);
        }
    }

 */

    private void attachListenersForCurrentRole() {
        if (playerRole == Role.SENDER) {
            addSendButtonListener();
            addTurnDoneButtonListener();
            answerListener(gamePin);
        } else {
            addYesButtonListener();
            addNoButtonListener();
            questionListener(gamePin);
        }
    }
/*
    private void clearAllRoleSpecificListeners() {
        view.getSendButton().clearListeners();
        view.getTurnDoneButton().clearListeners();
        view.getYesButton().clearListeners();
        view.getNoButton().clearListeners();
        System.out.println("Cleared all button listeners");

    }

 */

    private void clearAllRoleSpecificListeners() {
        if (sendListener != null) {
            view.getSendButton().removeListener(sendListener);
            sendListener = null;
        }
        if (turnDoneListener != null) {
            view.getTurnDoneButton().removeListener(turnDoneListener);
            turnDoneListener = null;
        }
        if (yesListener != null) {
            view.getYesButton().removeListener(yesListener);
            yesListener = null;
        }
        if (noListener != null) {
            view.getNoButton().removeListener(noListener);
            noListener = null;
        }
        System.out.println("✅ Cleared all button listeners");
    }


/*
    private void yesButtonListener() {
        view.getYesButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createAnswer("Yes", gamePin);
                System.out.println("Answer sent: Yes");
            }
        });
    }

 */

    private void addYesButtonListener() {
        yesListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createAnswer("", gamePin);
                FBI.createAnswer("Yes", gamePin);
                System.out.println("Answer sent: Yes");
            }
        };
        view.getYesButton().addListener(yesListener);
    }
/*
    private void noButtonListener() {
        view.getNoButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createAnswer("No", gamePin);
                System.out.println("Answer sent: No");
            }
        });
    }

 */

    private void addNoButtonListener() {
        noListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createAnswer("", gamePin);
                FBI.createAnswer("No", gamePin);
                System.out.println("Answer sent: No");
            }
        };
        view.getNoButton().addListener(noListener);
    }

    private void answerListener(String gamePin) {
        FBI.readAnswer(gamePin, answer -> {
            if (answer == null || answer.trim().isEmpty()) return;
            System.out.println("Answer received from firebase: " + answer);
            view.setReceivedAnswer(answer);
        });
    }

    @Override
    protected void handleInput() {

    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void render(SpriteBatch sb) {
        view.render();
        quitPopup.render();
    }

    @Override
    public void dispose() {
        clearAllRoleSpecificListeners();
        view.dispose();
        quitPopup.dispose();
    }
}

// this.playerRole = turn.equals("Player1") ? Role.SENDER : Role.RECEIVER;
// this.playerRole = turn.equals("Player2") ? Role.SENDER : Role.RECEIVER;
// this.playerRole = turn ? Role.SENDER : Role.RECEIVER;

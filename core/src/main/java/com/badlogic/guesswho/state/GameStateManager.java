package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.Stack;

public class GameStateManager {
    private Stack<State> states;

    public GameStateManager() {
        states = new Stack<State>();
    }

    public void push(State state){
        states.push(state);
    }

    //public void pop(State state){
    //    states.pop();
    //}

    public void pop() {
        states.pop();
        //State state = states.pop(); // remove top
        //state.dispose();            // dispose it DOBBELTSJEKK
        if (!states.isEmpty()) {
            states.peek().resume(); // resume previous
        }
    }


    public void set(State state){
        //states.pop();
        if (!states.isEmpty()) {
            states.pop().dispose();
        }
        states.push(state);
        //states.pop().dispose(); // Clean up current
        //states.push(state);
    }

    public void update(float dt){
        if (!states.isEmpty()) {
            states.peek().update(dt);
        }
    }

    public void render(SpriteBatch sb){
        if (!states.isEmpty()) {
            states.peek().render(sb);
        }
    }

}

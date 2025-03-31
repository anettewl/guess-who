package com.badlogic.guesswho.utils;

import com.badlogic.guesswho.model.UserModel;

public interface GamePinCallback {
    void onPinGenerated(String pin);
    void onError(String error);
}

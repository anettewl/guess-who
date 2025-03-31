package com.badlogic.guesswho.utils;

import com.badlogic.guesswho.model.UserModel;

/**
 * Callback interface for Firebase user operations
 */

public interface FirebaseUserCallback {
    void onUserLoaded(UserModel user);
    void onUserCreated(UserModel user);
    void onError(Exception e);
}

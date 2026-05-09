package com.iust.tts.helper;

public interface TTSStateListener {
    void onStart();

    void onDone();

    void onError();
}

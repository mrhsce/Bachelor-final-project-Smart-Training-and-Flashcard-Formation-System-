package com.iust.tts.helper;

import android.speech.tts.TextToSpeech;

public interface TTSStartupListener {
    void onSuccessfulInit(TextToSpeech tts);

    void onRequireLanguageData();

    void onWaitingForLanguageData();

    void onFailedToInit(String reason);
}

package com.iust.tts.helper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.speech.tts.TextToSpeech;


public class LangDataInstallReceiver extends BroadcastReceiver {

    private static final String PREFERENCES_NAME = "installedLanguageData";
    private static final String WAITING_PREFERENCE_NAME = "WAITING";

    public LangDataInstallReceiver() {
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals(TextToSpeech.Engine.ACTION_TTS_DATA_INSTALLED)) {
            setWaiting(context, false);
        }
    }

    public static boolean isWaiting(Context context) {
        return getSharedPreferences(context).getBoolean(WAITING_PREFERENCE_NAME, false);
    }

    public static void setWaiting(Context context, boolean waitingStatus) {
        Editor editor = getSharedPreferences(context).edit();
        editor.putBoolean(WAITING_PREFERENCE_NAME, waitingStatus);
        editor.commit();
    }

    private static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE);
    }
}
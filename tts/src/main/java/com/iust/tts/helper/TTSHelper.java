package com.iust.tts.helper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.speech.tts.TextToSpeech;

import static android.icu.lang.UCharacter.GraphemeClusterBreak.T;


public class TTSHelper {

    private static void installLanguageData(final Context context) {
        LangDataInstallReceiver.setWaiting(context, true);

        Intent installIntent = new Intent();
        installIntent.setAction(
                TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA);
        context.startActivity(installIntent);
    }

    public static void installLanguageData(Context context, Dialog ifAlreadyWaiting) {
        boolean alreadyDidThis = LangDataInstallReceiver.isWaiting(context);
        if (alreadyDidThis) {
            ifAlreadyWaiting.show();
        } else {
            installLanguageData(context);
        }
    }

    public static List<Locale> getLocalesSupported(TextToSpeech tts) {
        List<Locale> supportedLocales = new ArrayList<>();
        for (Locale loc : Locale.getAvailableLocales()) {
            try {
                if (isLanguageAvailable(loc, tts)) {
                    supportedLocales.add(loc);
                }
            } catch (NotSupportLangException e) {
            }

        }
        return supportedLocales;
    }

    public static boolean isLanguageAvailable(Locale language, TextToSpeech tts) throws NotSupportLangException {
        boolean available = false;
        switch (tts.isLanguageAvailable(language)) {
            case TextToSpeech.LANG_AVAILABLE:
            case TextToSpeech.LANG_COUNTRY_AVAILABLE:
            case TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE:
                available = true;
                break;
            case TextToSpeech.LANG_MISSING_DATA:
                available = false;
                break;
            case TextToSpeech.LANG_NOT_SUPPORTED:
                throw new NotSupportLangException("this lang was not support");
        }
        return available;
    }

    public static void tts(Context ctx, TextToSpeech tts, String text) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            ttsGreater21(ctx, tts, text);
        } else {
            ttsUnder20(ctx, tts, text);
        }
    }

    @SuppressWarnings("deprecation")
    private static void ttsUnder20(Context ctx, TextToSpeech tts, String text) {
        HashMap<String, String> map = new HashMap<>();
        map.put(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "MessageId");
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, map);
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private static void ttsGreater21(Context ctx, TextToSpeech tts, String text) {
        String utteranceId = ctx.hashCode() + "";
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId);
    }
}

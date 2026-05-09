package com.iust.tts;

import java.util.Locale;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.speech.tts.TextToSpeech;
import android.speech.tts.TextToSpeech.OnInitListener;
import android.speech.tts.TextToSpeech.OnUtteranceCompletedListener;
import android.speech.tts.UtteranceProgressListener;
import android.util.Log;

import com.iust.tts.helper.LangDataInstallReceiver;
import com.iust.tts.helper.NotSupportLangException;
import com.iust.tts.helper.TTSHelper;
import com.iust.tts.helper.TTSStartupListener;
import com.iust.tts.helper.TTSStateListener;

public class TTS {

    private TextToSpeech tts;
    private TTSStartupListener startupListener;
    private TTSStateListener stateListener;
    private Context context;
    private boolean isSuccessInit;
    private boolean isStateBeasy;

    public TTS(Context context, final Locale loc,
               TTSStartupListener startupListener, TTSStateListener stateListener) {

        this.startupListener = startupListener;
        this.stateListener = stateListener;
        this.context = context;
        this.isSuccessInit = false;
        this.isStateBeasy = false;
        createTextToSpeech(loc);
    }

    private void createTextToSpeech(final Locale locale) {
        tts = new TextToSpeech(context, new OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status == TextToSpeech.SUCCESS) {
                    setTextToSpeechSettings(locale);

                    if (Build.VERSION.SDK_INT <= 14) {
                        tts.setOnUtteranceCompletedListener(new OnUtteranceCompletedListener() {
                            @Override
                            public void onUtteranceCompleted(final String s) {
                                TTS.this.onDone(s);

                            }
                        });
                    } else {
                        tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
                            @Override
                            public void onStart(final String s) {
                                TTS.this.onStart(s);

                            }

                            @Override
                            public void onDone(final String s) {
                                TTS.this.onDone(s);
                            }

                            @Override
                            public void onError(final String s) {
                                TTS.this.onError(s);

                            }
                        });
                    }


                } else {
                    startupListener.onFailedToInit("OnInit faild");
                }
            }
        });
    }

    private void setTextToSpeechSettings(final Locale locale) {
        Locale defaultOrPassedIn = locale;

        if (locale == null) {
            defaultOrPassedIn = Locale.getDefault();
        }

        try {
            if (TTSHelper.isLanguageAvailable(defaultOrPassedIn, tts)) {
                tts.setLanguage(locale);
                startupListener.onSuccessfulInit(tts);
                TTS.this.isSuccessInit = true;
            } else {
                if (LangDataInstallReceiver.isWaiting(context)) {
                    startupListener.onWaitingForLanguageData();
                } else {
                    startupListener.onRequireLanguageData();
                }
            }
        } catch (NotSupportLangException e) {
            startupListener.onFailedToInit("not support language");
        }
    }

    private void onStart(String s) {
        //when api >= 15 called
        stateListener.onStart();
        isStateBeasy = true;
    }

    private void onDone(String s) {
        //allway called
        stateListener.onDone();
        isStateBeasy = false;
    }

    private void onError(String s) {
        //when api >= 15 called
        stateListener.onError();
        isStateBeasy = false;
    }

    public void speak(String text) {
        if (isSuccessInit){
            TTSHelper.tts(context, tts, text);
            isStateBeasy = true;
        }
        else {
            stateListener.onError();
        }
    }

    public void stop() {
        if (tts != null)
            tts.stop();

        isStateBeasy = false;
    }

    public void shutdownn() {
        if (tts != null)
            tts.shutdown();
        isStateBeasy = false;
    }

    public void downloadLanguageData(Dialog ifAlreadyWattingDialog) {
        TTSHelper.installLanguageData(context, ifAlreadyWattingDialog);
    }

    public boolean isSuccessInit(){
        return isSuccessInit;
    }

    public boolean isStateBeasy(){
        return isStateBeasy;
    }

}

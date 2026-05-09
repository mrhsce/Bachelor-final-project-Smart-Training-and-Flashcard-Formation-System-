package com.iust.staf.main.view;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.speech.tts.TextToSpeech;
import android.speech.tts.TextToSpeechService;
import android.support.annotation.Nullable;
import com.iust.staf.main.Tags;
import com.iust.tts.TTS;
import com.iust.tts.helper.TTSStartupListener;
import com.iust.tts.helper.TTSStateListener;
import java.util.Locale;

import static android.R.style.Widget;
import static com.iust.staf.main.view.WidgetProvider.ACTION_TTS_FINISH;

public class TTSService extends Service implements TTSStartupListener, TTSStateListener {

    private TTS tts;

    // *************************************** Service Override ************************************

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        tts = new TTS(this, Locale.US, this, this);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent.hasExtra(Tags.Stop)) {
            tts.stop();
        } else if (intent.hasExtra(Tags.Text)) {
            final String text = intent.getStringExtra(Tags.Text);
            if (!tts.isSuccessInit()) {
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        tts.speak(text);
                    }
                }, 1000);
            } else {
                tts.speak(text);
            }
        }
        return TextToSpeechService.START_NOT_STICKY;
    }


    @Override
    public void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdownn();
        }
        super.onDestroy();
    }

    // ******************************************* TTS Init ***************************************

    @Override
    public void onSuccessfulInit(TextToSpeech tts) {

    }

    @Override
    public void onRequireLanguageData() {

    }

    @Override
    public void onWaitingForLanguageData() {

    }

    @Override
    public void onFailedToInit(String reason) {

    }

    // ******************************************* TTS Speak ***************************************

    @Override
    public void onStart() {

    }

    @Override
    public void onDone() {
        //stopSelf();
        SendActionFinishSpeak();
    }

    @Override
    public void onError() {
        //stopSelf();
        SendActionFinishSpeak();
    }

    private void SendActionFinishSpeak() {
        WidgetProvider.ActionTTSFinish(this);
    }

    // ******************************************** methods ****************************************

    public static void StopSpeak(Context ctx) {
        Intent i = new Intent(ctx, TTSService.class);
        i.putExtra(Tags.Stop, true);
        ctx.startService(i);
    }

    public static void Speak(Context ctx, String text) {
        Intent i = new Intent(ctx, TTSService.class);
        i.putExtra(Tags.Text, text);
        ctx.startService(i);
    }

    public static void Init(Context ctx) {
        Intent i = new Intent(ctx, TTSService.class);
        ctx.startService(i);
    }

    // ********************************************** End ******************************************
}

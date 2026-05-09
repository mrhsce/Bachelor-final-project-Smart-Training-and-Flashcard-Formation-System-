package com.iust.staf.main.view;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.RemoteViews;
import com.iust.staf.R;

import static com.iust.staf.helper.simple.Helper.context;

public abstract class WidgetProvider extends AppWidgetProvider {


    protected static RemoteViews remoteViews;
    protected static ComponentName thisWidget;

    // ******************************************* Constant ***************************************

    protected static final String ACTION_HOME               = "ACTION_HOME";
    protected static final String ACTION_NEXT_CARD          = "ACTION_NEXT_CARD";
    protected static final String ACTION_BEFORE_CARD        = "ACTION_BEFORE_CARD";
    protected static final String ACTION_NEXT_SUBJECT       = "ACTION_NEXT_SUBJECT";
    protected static final String ACTION_BEFORE_SUBJECT     = "ACTION_BEFORE_SUBJECT";
    protected static final String ACTION_SWITCH_MODE        = "ACTION_SWITCH_MODE";
    protected static final String ACTION_SHOW_FRONT_CARD    = "ACTION_SHOW_FRONT_CARD";
    protected static final String ACTION_SHOW_BACK_CARD     = "ACTION_SHOW_BACK_CARD";
    protected static final String ACTION_ANSWER_YES         = "ACTION_ANSWER_YES";
    protected static final String ACTION_ANSWER_NO          = "ACTION_ANSWER_NO";
    protected static final String ACTION_TTS_BTN            = "ACTION_TTS_BTN";
    protected static final String ACTION_TTS_FINISH         = "ACTION_TTS_FINISH";
    protected static final String ACTION_LINK               = "ACTION_LINK";
    protected static final String ACTION_UPDATE             = "ACTION_UPDATE00";

    // ******************************************* Variables ***************************************

    protected static Context ctx;
    protected boolean isCardBack;

    // ******************************************* Override ****************************************

    @Override
    public void onEnabled(Context context) {
        ctx = context;
        super.onEnabled(context);
    }

    @Override
    public void onDisabled(Context context) {
        ctx = context;
        super.onDisabled(context);
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        ctx = context;
        updateWidget(appWidgetManager);
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        ctx = context;
        init(false);

        super.onReceive(context, intent);
        try{
            if (ACTION_HOME.equals(intent.getAction())) {
                Home();
            } else if (ACTION_NEXT_CARD.equals(intent.getAction())) {
                NextCard();
            } else if (ACTION_BEFORE_CARD.equals(intent.getAction())) {
                BeforeCard();
            } else if (ACTION_SWITCH_MODE.equals(intent.getAction())) {
                SwitchModeWidget();
            } else if (ACTION_NEXT_SUBJECT.equals(intent.getAction())) {
                NextSubject();
            } else if (ACTION_BEFORE_SUBJECT.equals(intent.getAction())) {
                BeforeSubject();
            } else if (ACTION_SHOW_BACK_CARD.equals(intent.getAction())) {
                ShowBackCard();
            } else if (ACTION_SHOW_FRONT_CARD.equals(intent.getAction())) {
                ShowFrontCard();
            } else if (ACTION_ANSWER_NO.equals(intent.getAction())) {
                AnswerNo();
            } else if (ACTION_ANSWER_YES.equals(intent.getAction())) {
                AnswerYes();
            } else if (ACTION_TTS_BTN.equals(intent.getAction())){
                TtsBtn();
            } else if (ACTION_TTS_FINISH.equals(intent.getAction())){
                TtsFinish();
            }  else if (ACTION_UPDATE.equals(intent.getAction())){
                updateWidget(AppWidgetManager.getInstance(ctx));
            } else if (ACTION_LINK.equals(intent.getAction())){
                OpenLink();
            }
        }catch (Exception e){
            init(true);
            updateWidget(AppWidgetManager.getInstance(ctx));
        }
    }

    // ********************************************* Init ******************************************

    private void init(boolean force){
        if (thisWidget == null || force)
            thisWidget = new ComponentName(ctx, getClass());

        if (remoteViews == null || force){
            remoteViews = new RemoteViews(ctx.getPackageName(), R.layout.widget_layout);
        }

        activeClickableViews(remoteViews);

        remoteViews.setBoolean(R.id.arrow_right_subject, "setEnabled", true);
        remoteViews.setBoolean(R.id.arrow_left_subject, "setEnabled", true);
        remoteViews.setBoolean(R.id.arrow_right_card, "setEnabled", true);
        remoteViews.setBoolean(R.id.arrow_left_card, "setEnabled", true);
        remoteViews.setViewVisibility(R.id.no_card, View.GONE);
        remoteViews.setViewVisibility(R.id.back_card, View.GONE);
        remoteViews.setViewVisibility(R.id.front_card, View.VISIBLE);

        remoteViews.setViewVisibility(R.id.card_front_container, View.GONE);
        remoteViews.setViewVisibility(R.id.card_multi_container, View.GONE);
        remoteViews.setViewVisibility(R.id.card_back_container, View.VISIBLE);
        isCardBack = false;
    }

    // ******************************************* Abstract ****************************************

    protected abstract void AnswerYes();

    protected abstract void AnswerNo();

    protected abstract void ShowFrontCard();

    protected abstract void ShowBackCard();

    protected abstract void BeforeSubject();

    protected abstract void NextSubject();

    protected abstract void SwitchModeWidget();

    protected abstract void BeforeCard();

    protected abstract void NextCard();

    protected abstract void Home();

    protected abstract void TtsFinish();

    protected abstract void TtsBtn();

    protected abstract void OpenLink();

    protected abstract void updateWidget(AppWidgetManager appWidgetManager);

    // ****************************************** View Helper **************************************

    protected void activeClickableViews(RemoteViews remoteViews) {
        setOnClickListerner(remoteViews, R.id.home_btn, ACTION_HOME);

        setOnClickListerner(remoteViews, R.id.arrow_left_card, ACTION_BEFORE_CARD);
        setOnClickListerner(remoteViews, R.id.arrow_right_card, ACTION_NEXT_CARD);

        setOnClickListerner(remoteViews, R.id.arrow_left_subject, ACTION_BEFORE_SUBJECT);
        setOnClickListerner(remoteViews, R.id.arrow_right_subject, ACTION_NEXT_SUBJECT);

        setOnClickListerner(remoteViews, R.id.top_right, ACTION_SWITCH_MODE);

        setOnClickListerner(remoteViews, R.id.cardBack, ACTION_SHOW_BACK_CARD);
        setOnClickListerner(remoteViews, R.id.cardFront, ACTION_SHOW_FRONT_CARD);

        setOnClickListerner(remoteViews, R.id.card_no, ACTION_ANSWER_NO);
        setOnClickListerner(remoteViews, R.id.card_yes, ACTION_ANSWER_YES);

        setOnClickListerner(remoteViews, R.id.tts_btn, ACTION_TTS_BTN);
        setOnClickListerner(remoteViews, R.id.tts_btn2, ACTION_TTS_BTN);

        setOnClickListerner(remoteViews, R.id.link,     ACTION_LINK);
    }

    private void setOnClickListerner(RemoteViews view, int imageId, String action) {
        Intent intent2 = new Intent(ctx, getClass());
        intent2.setAction(action);
        view.setOnClickPendingIntent(imageId, PendingIntent.getBroadcast(ctx, 0, intent2, 0));
    }

    public static void ActionTTSFinish(Context ctx) {
        Intent i = new Intent(ctx, WidgetHandler.class);
        i.setAction(ACTION_TTS_FINISH);
        ctx.sendBroadcast(i);
    }

    public static void ActionUpdateWidget(Context ctx) {
        Intent i = new Intent(ctx, WidgetHandler.class);
        i.setAction(ACTION_UPDATE);
        ctx.sendBroadcast(i);
    }

    // ********************************************** End ******************************************
} 
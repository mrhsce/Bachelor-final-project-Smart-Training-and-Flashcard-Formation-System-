package com.iust.staf.main.view;

import android.appwidget.AppWidgetManager;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.View;

import com.iust.staf.R;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.helper.storage.database.models.subfield.RealmSubfield;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;
import com.iust.staf.helper.storage.database.models.word.RealmWord;
import com.iust.staf.helper.storage.database.models.word.Word;
import com.iust.staf.main.view.activitys.MainActivity;

import java.security.acl.LastOwnerException;
import java.util.ArrayList;

import static android.icu.lang.UCharacter.GraphemeClusterBreak.L;

public class WidgetHandler extends WidgetProvider {

    // ******************************************* Constant ****************************************

    private static final int MODE_REVIEW = R.string.mode_review;
    private static final int MODE_LITNER = R.string.mode_litner;
    private static final int MODE_DEFAULT = MODE_REVIEW;

    // ******************************************* Variables ***************************************

    private static int modeWidget = MODE_DEFAULT;

    private static int indexInSubjectArray = -1;
    private static ArrayList<Subfield> subjectArray;

    private static int indexInWordArray = 0;
    private static ArrayList<Word> wordArray;

    private static boolean isTTSActive = false;

    // ******************************************* Override ****************************************

    private void updateWord() {
        if (indexInWordArray >= 0 && indexInWordArray < wordArray.size()) {

            remoteViews.setTextViewText(R.id.subfield_widget, getSubFieldStringTextView());
            remoteViews.setTextViewText(R.id.card_number, (indexInWordArray+1)  + "/" + wordArray.size());
            remoteViews.setTextViewText(R.id.level, "Level:" + String.valueOf(getWordBase().getLevel()));

            remoteViews.setTextViewText(R.id.word_name, getWordBase().getTitle());
            remoteViews.setTextViewText(R.id.word_name_back, getWordBase().getTitle());

            remoteViews.setTextViewText(R.id.word_def, getWordBase().getEnglishDescription());

            String link = getWordBase().getLink();
            if (link != null && !link.equals("")){
                remoteViews.setTextViewText(R.id.link, Html.fromHtml("<a href='"+link+"'>"+"link"+"</a>"));

            }else{
                remoteViews.setViewVisibility(R.id.link, View.GONE);
            }

        } else{
            MakeStateNoWord(true);
        }
    }

    @Override
    protected void AnswerYes() {
        indexInWordArray++;
        updateWord();
        ShowFrontCard();
    }

    @Override
    protected void AnswerNo() {
        indexInWordArray++;
        updateWord();
        ShowFrontCard();
    }

    @Override
    protected void ShowFrontCard() {
        isCardBack = false;
        remoteViews.setViewVisibility(R.id.no_card, View.GONE);
        remoteViews.setViewVisibility(R.id.back_card, View.GONE);
        remoteViews.setViewVisibility(R.id.front_card, View.VISIBLE);

        if (modeWidget == MODE_LITNER) {
            remoteViews.setViewVisibility(R.id.card_front_container, View.GONE);
            remoteViews.setViewVisibility(R.id.card_multi_container, View.GONE);
        } else {
            remoteViews.setViewVisibility(R.id.card_front_container, View.GONE);
            remoteViews.setViewVisibility(R.id.card_multi_container, View.GONE);
        }

        remoteViews.setViewVisibility(R.id.card_back_container, View.VISIBLE);


        updateWidget(AppWidgetManager.getInstance(ctx));
    }

    @Override
    protected void ShowBackCard() {
        isCardBack = true;
        remoteViews.setViewVisibility(R.id.no_card, View.GONE);
        remoteViews.setViewVisibility(R.id.back_card, View.VISIBLE);
        remoteViews.setViewVisibility(R.id.front_card, View.GONE);

        if (modeWidget == MODE_LITNER) {
            remoteViews.setViewVisibility(R.id.card_front_container, View.GONE);
            remoteViews.setViewVisibility(R.id.card_multi_container, View.VISIBLE);
        } else {
            remoteViews.setViewVisibility(R.id.card_front_container, View.VISIBLE);
            remoteViews.setViewVisibility(R.id.card_multi_container, View.GONE);
        }

        remoteViews.setViewVisibility(R.id.card_back_container, View.GONE);

        updateWidget(AppWidgetManager.getInstance(ctx));
    }

    @Override
    protected void BeforeSubject() {
        if (indexInSubjectArray == -1)
            indexInSubjectArray = subjectArray.size() - 1;
        else
            indexInSubjectArray--;

        indexInWordArray = 0;
        updateWord();
        ShowFrontCard();
    }

    @Override
    protected void NextSubject() {
        if (indexInSubjectArray == subjectArray.size() - 1)
            indexInSubjectArray = -1;
        else
            indexInSubjectArray++;

        indexInWordArray = 0;
        updateWord();
        ShowFrontCard();
    }

    @Override
    protected void SwitchModeWidget() {
        if (modeWidget == MODE_LITNER)
            modeWidget = MODE_REVIEW;
        else
            modeWidget = MODE_LITNER;

        remoteViews.setTextViewText(R.id.modeWidget, ctx.getString(modeWidget));

        ShowFrontCard();
    }

    @Override
    protected void BeforeCard() {
        indexInWordArray--;
        updateWord();
        ShowFrontCard();
    }

    @Override
    protected void NextCard() {
        indexInWordArray++;
        updateWord();
        ShowFrontCard();
    }

    @Override
    protected void Home() {
        Intent intent2 = new Intent(ctx, MainActivity.class);
        intent2.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        ctx.startActivity(intent2);
    }

    @Override
    protected void TtsFinish() {
        isTTSActive = false;
        updateWidget(AppWidgetManager.getInstance(ctx));
    }

    @Override
    protected void TtsBtn() {
        if (isTTSActive) {
            isTTSActive = false;
            TTSService.StopSpeak(ctx);
        } else {
            isTTSActive = true;
            TTSService.Speak(ctx, getWordBase().getTitle());
        }

        updateWidget(AppWidgetManager.getInstance(ctx));
    }

    @Override
    protected void OpenLink() {
        String url = getWordBase().getLink();
        Intent i = new Intent(Intent.ACTION_VIEW);
        i.setData(Uri.parse(url));
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        ctx.startActivity(i);
    }

    @Override
    protected void updateWidget(AppWidgetManager appWidgetManager) {
        TTSInitUpdate();
        subjectArray = DbQueryHelper.getAllSubFieldsActivedAndNotFinished();
        CheckSubjectArray();

        appWidgetManager.updateAppWidget(thisWidget, remoteViews);
    }

    // ********************************************* Helper ****************************************

    private void TTSInitUpdate(){
        TTSService.Init(ctx);
        if (isTTSActive){
            if(isCardBack){
                remoteViews.setImageViewResource(R.id.tts_btn2, R.drawable.stop_small);
            }else{
                remoteViews.setImageViewResource(R.id.tts_btn, R.drawable.stop);
            }
        }
        else{
            if(isCardBack){
                remoteViews.setImageViewResource(R.id.tts_btn2, R.drawable.speak_small);
            }else{
                remoteViews.setImageViewResource(R.id.tts_btn, R.drawable.speak);
            }
        }
    }

    private void MakeStateNoWord(boolean isExistActiveSubField){

        if (isExistActiveSubField)
            remoteViews.setTextViewText(R.id.no_card_des, ctx.getString(R.string.no_word_exist_des));

        remoteViews.setViewVisibility(R.id.no_card, View.VISIBLE);
        remoteViews.setViewVisibility(R.id.back_card, View.GONE);
        remoteViews.setViewVisibility(R.id.front_card, View.GONE);

        remoteViews.setViewVisibility(R.id.card_front_container, View.GONE);
        remoteViews.setViewVisibility(R.id.card_multi_container, View.GONE);
        remoteViews.setViewVisibility(R.id.card_back_container, View.GONE);

        remoteViews.setBoolean(R.id.arrow_right_card, "setEnabled", false);
        remoteViews.setBoolean(R.id.arrow_left_card, "setEnabled", false);
    }

    private void MakeStateNoSubField(){

        remoteViews.setTextViewText(R.id.sub_field_text, ctx.getString(R.string.no_sub_field_exist));
        remoteViews.setBoolean(R.id.arrow_right_subject, "setEnabled", false);
        remoteViews.setBoolean(R.id.arrow_left_subject, "setEnabled", false);

        remoteViews.setTextViewText(R.id.no_card_des, ctx.getString(R.string.no_sub_field_exist_des));

        MakeStateNoWord(false);
    }

    private void setSubFieldText(){
        String subField;
        if (indexInSubjectArray == -1)
            subField = ctx.getString(R.string.all_sub_field);
        else
            subField = subjectArray.get(indexInSubjectArray).getBaseSubfield().getFormatedTitle();

        remoteViews.setTextViewText(R.id.sub_field_text, subField);
    }

    private void CheckSubjectArray(){
        if (subjectArray.size() == 0){
            MakeStateNoSubField();
        }else{
            setSubFieldText();
            if (indexInSubjectArray == -1){
                wordArray = DbQueryHelper.getAllWordsOfSubfields(subjectArray);
            } else{
                wordArray = DbQueryHelper.getAllWordsOfSubfield(subjectArray.get(indexInSubjectArray));
            }
            CheckWordArray();
        }
    }

    private void CheckWordArray(){
        if (wordArray.size() != 0) {
            CheckFirstWordState();
            CheckLastWordState();
            updateWord();
        } else {
            MakeStateNoWord(true);
        }
    }

    private void CheckLastWordState(){
        if (indexInWordArray == wordArray.size() - 1) {
            remoteViews.setBoolean(R.id.arrow_right_card, "setEnabled", false);
        } else {
            remoteViews.setBoolean(R.id.arrow_right_card, "setEnabled", true);
        }
    }

    private void CheckFirstWordState(){
        if (indexInWordArray == 0) {
            remoteViews.setBoolean(R.id.arrow_left_card, "setEnabled", false);
        } else {
            remoteViews.setBoolean(R.id.arrow_left_card, "setEnabled", true);
        }
    }

    private RealmWord getWordBase(){
        return wordArray.get(indexInWordArray).getBaseWord();
    }

    private RealmSubfield getSubFieldBase(){
        return subjectArray.get(indexInSubjectArray).getBaseSubfield();
    }

    private String getSubFieldStringTextView(){
        if (indexInSubjectArray == -1){
            return getWordBase().getSubFieldName();
        }else{
            return getSubFieldBase().getTitle();
        }
    }

    // ********************************************** End ******************************************
}

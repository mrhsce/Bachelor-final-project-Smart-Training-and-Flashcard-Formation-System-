package com.iust.staf.helper.storage.database.models.subfield;


import com.iust.staf.helper.storage.database.models.testResult.RealmTestResult;
import com.iust.staf.helper.storage.database.models.word.RealmWord;

import io.realm.RealmList;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class RealmSubfield extends RealmObject {

    // ***************************************** Variables *****************************************

    @PrimaryKey
    private String title;
    private String persianTitle;
    private String link;
    private RealmList<RealmWord> wordsList;
    private RealmList<RealmTestResult> resultsList;
    private boolean hasWord;
    //TODO add constants
    private int state; //0: not started 1:studying 2:finished

    // **************************************** Constructors ***************************************

    public RealmSubfield() {

    }

    public RealmSubfield(String title, String persianTitle, String link, RealmList<RealmWord> wordsList, RealmList<RealmTestResult>
            resultsList, boolean hasWord, int state) {
        this.title = title;
        this.persianTitle = persianTitle;
        this.link = link;
        this.wordsList = wordsList;
        this.resultsList = resultsList;
        this.hasWord = hasWord;
        this.state = state;
    }

    // ****************************************** Getters ******************************************

    public String getTitle() {
        return title;
    }

    public String getFormatedTitle(){
        try {
            return title.split("--")[1];
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
            return title;
        }
    }

    public String getPersianTitle() {
        return persianTitle;
    }

    public String getLink() {
        return link;
    }

    public RealmList<RealmWord> getWordsList() {
        return wordsList;
    }

    public RealmList<RealmTestResult> getResultsList() {
        return resultsList;
    }

    public boolean getHasWord() {
        return hasWord;
    }

    public int getState() {
        return state;
    }

    // ****************************************** Setters ******************************************

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPersianTitle(String persianTitle) {
        this.persianTitle = persianTitle;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setWordsList(RealmList<RealmWord> wordsList) {
        this.wordsList = wordsList;
    }

    public void setResultsList(RealmList<RealmTestResult> resultsList) {
        this.resultsList = resultsList;
    }

    public void setHasWord(boolean hasWord) {
        this.hasWord = hasWord;
    }

    public void setState(int state) {
        this.state = state;
    }

    // ******************************************** End ********************************************

}

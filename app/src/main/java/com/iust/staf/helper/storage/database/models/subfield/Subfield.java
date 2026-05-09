package com.iust.staf.helper.storage.database.models.subfield;

import com.iust.staf.helper.simple.Helper;
import com.iust.staf.helper.simple.MessageHelper;
import com.iust.staf.helper.storage.AssetHelper;
import com.iust.staf.helper.storage.database.controler.Db;
import com.iust.staf.helper.storage.database.controler.DbManipulationHelper;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.helper.storage.database.models.testResult.RealmTestResult;
import com.iust.staf.helper.storage.database.models.testResult.TestResult;
import com.iust.staf.helper.storage.database.models.word.RealmWord;
import com.iust.staf.helper.storage.database.models.word.Word;
import com.iust.staf.main.view.WidgetProvider;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import io.realm.RealmList;


public class Subfield {

    // ************************************* Constants *********************************************

    public static final int SUBFIELD_NOT_STARTED = 0;
    public static final int SUBFIELD_BEING_STUDIED = 1;
    public static final int SUBFIELD_FINISHED = 2;

    // ***************************************** Variables *****************************************

    private RealmSubfield realmSubfield;

    // **************************************** Constructors ***************************************

    public Subfield(RealmSubfield realmSubfield) {
        this.realmSubfield = realmSubfield;
    }

    public Subfield(String title, String persianTitle, String link, RealmList<RealmWord> wordsList, RealmList<RealmTestResult>
            resultsList, boolean hasWord, int state) {
        this.realmSubfield = new RealmSubfield(title, persianTitle, link, wordsList, resultsList, hasWord, state);
    }

    public Subfield(String title, String persianTitle, String link, RealmList<RealmWord> wordsList, boolean hasWord, int state) {
        this.realmSubfield = new RealmSubfield(title, persianTitle, link, wordsList,
                new RealmList<RealmTestResult>(), hasWord, state);
    }

    public Subfield(String title, String persianTitle, String link) {
        this.realmSubfield = new RealmSubfield(title, persianTitle, link, new RealmList<RealmWord>(),
                new RealmList<RealmTestResult>(), false, 0);
    }

    // ****************************************** Setters ******************************************

    public void setNotStarted() {
        Db.getDB().beginTransaction();
        realmSubfield.setState(SUBFIELD_NOT_STARTED);
        Db.getDB().commitTransaction();
    }

    public void setFinished() {
        Db.getDB().beginTransaction();
        realmSubfield.setState(SUBFIELD_FINISHED);
        Db.getDB().commitTransaction();
        WidgetProvider.ActionUpdateWidget(Helper.getContext());
    }

    public void setBeingStudied() {
        Db.getDB().beginTransaction();
        realmSubfield.setState(SUBFIELD_BEING_STUDIED);
        Db.getDB().commitTransaction();
        WidgetProvider.ActionUpdateWidget(Helper.getContext());
    }

    // ****************************************** Getters ******************************************

    public RealmSubfield getBaseSubfield() {
        return realmSubfield;
    }

    public int getWordCounts() {
        if(realmSubfield.getWordsList() != null)
            return realmSubfield.getWordsList().size();
        else
            return 0;
    }

    public String getState() {
        switch (realmSubfield.getState()) {
            case Subfield.SUBFIELD_NOT_STARTED:
                return "not started";
            case Subfield.SUBFIELD_BEING_STUDIED:
                return "being studied";
            case Subfield.SUBFIELD_FINISHED:
                return "finished";
        }
        return "not started";
    }

    public Integer getProgressPercentage() {
        Integer percentage = 0;

        for (Word word : DbQueryHelper.getAllWordsOfSubfield(this)) {
            percentage += word.getBaseWord().getLevel();
        }
        float result = percentage /
                (float) (getWordCounts() * 6);
        result *= 100;
        return (int) result;
    }

    public Integer getLearntCardCount() {
        Integer count = 0;

        for (Word word : DbQueryHelper.getAllWordsOfSubfield(this)) {
            if (word.getBaseWord().getState() == Word.WORD_FINISHED)
                count++;
        }
        return count;
    }

    public Integer getBeingLearntCardCount() {
        Integer count = 0;

        for (Word word : DbQueryHelper.getAllWordsOfSubfield(this)) {
            if (word.getBaseWord().getState() == Word.WORD_BEING_STUDIED ||
                    word.getBaseWord().getState() == Word.WORD_BEING_STUDIED_PENDING)
                count++;
        }
        return count;
    }

    public Integer getCountOfCardsWithLevel(Integer level){
        Integer count = 0;

        for (Word word : DbQueryHelper.getAllWordsOfSubfield(this)) {
            if (word.getBaseWord().getLevel() == level)
                count++;
        }
        return count;
    }

    public TestResult getLatestTestResult(){
        return DbQueryHelper.getTheLatestTestResultsOfSubfield(realmSubfield.getTitle());
    }

    public void reset(){

    }

    // ****************************************** Helper *******************************************

    public boolean fillSubfieldWithWordsFromJson() {
        if (!realmSubfield.getHasWord()) {
            if (fillSubfieldWithWordsFromJson(AssetHelper.readAssetResourceAsString("json/" +
                    realmSubfield.getTitle() + ".json"))) {
                Db.getDB().beginTransaction();
                realmSubfield.setHasWord(true);
                Db.getDB().commitTransaction();
                return true;
            }
        }
        return false;
    }

    private boolean fillSubfieldWithWordsFromJson(String text) {
        try {
            JSONObject mainObject = new JSONObject(text);
            JSONArray words = mainObject.getJSONArray("words");
            ArrayList<Word> wordList = new ArrayList<>();
            for (int i = 0; i < words.length(); i++) {
                JSONObject object = words.getJSONObject(i);
                String title = object.getString("name").replaceAll("[^a-zA-Z0-9\\s.,_-]", "");
                String englishDef = object.getString("def").replaceAll("[^a-zA-Z0-9\\s.,_-]", "");
                String link = realmSubfield.getLink() + object.getString("link");

                Word word = new Word(title, englishDef, link, realmSubfield.getTitle());
                DbManipulationHelper.addWord(word);
                wordList.add(word);
                MessageHelper.Log("The word with name: " + word.getBaseWord().getTitle() + " has been added");
            }
            if (DbManipulationHelper.AddWordListToSubfield(realmSubfield.getTitle(), wordList)) {
                MessageHelper.Log("The subfield with name: " + realmSubfield.getTitle() + " has been populated with words");
                return true;
            } else {
                throw new ClassNotFoundException("Error populating subfield with name: " + realmSubfield.getTitle());
            }
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ******************************************** End ********************************************
}

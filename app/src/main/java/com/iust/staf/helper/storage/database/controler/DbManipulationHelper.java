package com.iust.staf.helper.storage.database.controler;


import com.iust.staf.helper.simple.MessageHelper;
import com.iust.staf.helper.storage.database.models.field.Field;
import com.iust.staf.helper.storage.database.models.field.RealmField;
import com.iust.staf.helper.storage.database.models.subfield.RealmSubfield;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;
import com.iust.staf.helper.storage.database.models.testResult.RealmTestResult;
import com.iust.staf.helper.storage.database.models.testResult.TestResult;
import com.iust.staf.helper.storage.database.models.word.RealmWord;
import com.iust.staf.helper.storage.database.models.word.Word;

import java.util.ArrayList;

import io.realm.RealmList;

public class DbManipulationHelper {

    // ******************************************* Adders ******************************************

    public static RealmField addField(Field field) {
        Db.getDB().beginTransaction();
        Db.getDB().copyToRealmOrUpdate(field.getBaseField());
        Db.getDB().commitTransaction();
        return field.getBaseField();
    }

    public static RealmSubfield addSubfield(Subfield subfield) {
        Db.getDB().beginTransaction();
        Db.getDB().copyToRealmOrUpdate(subfield.getBaseSubfield());
        Db.getDB().commitTransaction();
        return subfield.getBaseSubfield();
    }

    public static RealmWord addWord(Word word) {
        Db.getDB().beginTransaction();
        Db.getDB().copyToRealm(word.getBaseWord());
        Db.getDB().commitTransaction();
        return word.getBaseWord();
    }

    public static RealmTestResult addResult(TestResult result) {
        Db.getDB().beginTransaction();
        Db.getDB().copyToRealm(result.getBaseTestResult());
        Db.getDB().commitTransaction();
        return result.getBaseTestResult();
    }

    // ************************************** subfield update **************************************

    public static boolean AddWordListToSubfield(String subfieldTitle, ArrayList<Word> words) {
        MessageHelper.Log("The subfield title is: " + subfieldTitle);
        RealmSubfield realmSubfield = Db.getDB().where(RealmSubfield.class).equalTo(
                "title", subfieldTitle).findFirst();
        if (realmSubfield != null){
            Db.getDB().beginTransaction();
            realmSubfield.setWordsList(new RealmList<RealmWord>());
            for(Word word : words){
                realmSubfield.getWordsList().add(word.getBaseWord());
            }
            Db.getDB().commitTransaction();
            return true;
        }
        else{
            return false;
        }
    }

    public static boolean addTestResultToSubfield(String subfieldTitle, TestResult testResult){
        MessageHelper.Log("The subfield title is: " + subfieldTitle);
        RealmSubfield realmSubfield = Db.getDB().where(RealmSubfield.class).equalTo(
                "title", subfieldTitle).findFirst();
        if (realmSubfield != null){
            Db.getDB().beginTransaction();
            realmSubfield.getResultsList().add(testResult.getBaseTestResult());
            Db.getDB().commitTransaction();
            return true;
        }
        else{
            return false;
        }
    }

    // ******************************************** End ********************************************

}

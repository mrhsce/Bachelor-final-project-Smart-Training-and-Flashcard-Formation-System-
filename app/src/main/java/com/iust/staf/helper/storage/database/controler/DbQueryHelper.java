package com.iust.staf.helper.storage.database.controler;


import com.iust.staf.helper.storage.database.models.field.Field;
import com.iust.staf.helper.storage.database.models.field.RealmField;
import com.iust.staf.helper.storage.database.models.subfield.RealmSubfield;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;
import com.iust.staf.helper.storage.database.models.testResult.RealmTestResult;
import com.iust.staf.helper.storage.database.models.testResult.TestResult;
import com.iust.staf.helper.storage.database.models.word.RealmWord;
import com.iust.staf.helper.storage.database.models.word.Word;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;

import io.realm.RealmList;
import io.realm.RealmResults;

public class DbQueryHelper {

    // *************************************** fields **********************************************

    public static ArrayList<Field> getAllFields() {
        ArrayList<Field> fields = new ArrayList<>();
        for (RealmField realmField : getAllRealmFields()) {
            fields.add(new Field(realmField));
        }
        return fields;
    }

    public static RealmResults<RealmField> getAllRealmFields() {
        return Db.getDB().where(RealmField.class).findAll();
    }

    public static Field getFieldByName(String name) {
        RealmField realmField = Db.getDB().where(RealmField.class).equalTo("title", name).findFirst();
        if (realmField != null) {
            return new Field(realmField);
        } else {
            return null;
        }
    }

    public static ArrayList<String> getAllFieldsNames() {
        ArrayList<String> strings = new ArrayList<>();
        for (RealmField field : getAllRealmFields()) {
            strings.add(field.getTitle());
        }
        return strings;
    }

    // ************************************* sub-fields ********************************************

    public static ArrayList<Subfield> getAllSubFields() {
        return toSubfieldArrayList(getAllRealmSubFields());
    }

    public static ArrayList<Subfield> getAllSubFieldsActivedAndNotFinished() {
        return toSubfieldArrayList(getAllRealmSubFieldsActivedAndNotFinished());
    }

    public static RealmResults<RealmSubfield> getAllRealmSubFieldsActivedAndNotFinished() {
        return Db.getDB().where(RealmSubfield.class).equalTo("state", Subfield.SUBFIELD_BEING_STUDIED).findAll();
    }

    public static RealmResults<RealmSubfield> getAllRealmSubFields() {
        return Db.getDB().where(RealmSubfield.class).findAll();
    }

    public static ArrayList<Subfield> getAllSubfieldsOfField(String name) {
        return toSubfieldArrayList(getAllRealmSubfieldsOfField(name));
    }

    public static RealmList<RealmSubfield> getAllRealmSubfieldsOfField(String name) {
        Field field = getFieldByName(name);
        if (field != null) {
            return field.getBaseField().getSubfieldsList();
        } else {
            return null;
        }
    }

    public static ArrayList<String> getAllSubfieldsNamesOfField(String name) {
        ArrayList<String> strings = new ArrayList<>();
        for (RealmSubfield subfield : getAllRealmSubfieldsOfField(name)) {
            strings.add(subfield.getTitle());
        }
        return strings;
    }

    public static Subfield getSubfieldByName(String name) {
        RealmSubfield realmSubfield = Db.getDB().where(RealmSubfield.class).equalTo("title", name).findFirst();
        if (realmSubfield != null) {
            return new Subfield(realmSubfield);
        } else {
            return null;
        }
    }

    public static Integer getSubfieldState(String name) {
        return getSubfieldByName(name).getBaseSubfield().getState();
    }

    public static String getRealNameOfSubfield(String title) {
        try {
            return title.split("--")[1];
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
            return title;
        }

    }

    public static String getParentNameOfSubfield(String title) {
        try {
            return title.split("--")[0];
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
            return title;
        }
    }

    private static ArrayList<Subfield> toSubfieldArrayList(RealmResults<RealmSubfield> realmSubfields) {
        ArrayList<Subfield> subFields = new ArrayList<>();
        for (RealmSubfield realmSubField : realmSubfields) {
            subFields.add(new Subfield(realmSubField));
        }
        return subFields;
    }

    private static ArrayList<Subfield> toSubfieldArrayList(RealmList<RealmSubfield> realmSubfields) {
        ArrayList<Subfield> subFields = new ArrayList<>();
        for (RealmSubfield realmSubField : realmSubfields) {
            subFields.add(new Subfield(realmSubField));
        }
        return subFields;
    }

    // ***************************************** word **********************************************

    public static ArrayList<Word> getAllWordsOfSubfields(ArrayList<Subfield> subfields) {
        ArrayList<Word> words = new ArrayList<>();
        for (int i = 0 ; i < subfields.size() ; i ++){
            Subfield subfield = subfields.get(i);
            ArrayList<Word> w = getAllWordsOfSubfield(subfield);
            for (int j = 0;j < w.size() ; j++){
                words.add(w.get(j));
            }
        }
        return words;
    }

    public static ArrayList<Word> getAllWordsOfSubfield(Subfield subfield) {
        ArrayList<Word> words = new ArrayList<>();
        for (RealmWord realmWord : getAllRealmWordsOfSubfield(subfield)) {
            words.add(new Word(realmWord));
        }
        return words;
    }

    public static ArrayList<Word> getAllWordsOfSubfield(String name) {
        ArrayList<Word> words = new ArrayList<>();
        for (RealmWord realmWord : getAllRealmWordsOfSubfield(name)) {
            words.add(new Word(realmWord));
        }
        return words;
    }

    public static RealmList<RealmWord> getAllRealmWordsOfSubfield(Subfield subfield) {
        return subfield.getBaseSubfield().getWordsList();
    }

    public static RealmList<RealmWord> getAllRealmWordsOfSubfield(String name) {
        return getSubfieldByName(name).getBaseSubfield().getWordsList();
    }

    public static ArrayList<Word> getRandomWordsFromSubfield(String name, Integer count) {
        ArrayList<Word> words = getAllWordsOfSubfield(name);
        if (count >= words.size()) {
            return words;
        } else {
            ArrayList<Word> results = new ArrayList<>();
            Random random = new Random();
            while (results.size() < count) {
                int selection = random.nextInt(words.size());
                results.add(words.get(selection));
                words.remove(selection);
            }
            return results;
        }
    }

    // *************************************** testResult ******************************************

    public static TestResult getTheLatestTestResultsOfSubfield(String name){
        RealmTestResult realmTestResult =  getTheLatestRealmTestResultsOfSubfield(name);
        if(realmTestResult == null)
            return null;
        return new TestResult(realmTestResult);
    }

    public static RealmTestResult getTheLatestRealmTestResultsOfSubfield(String name){
        if(getSubfieldByName(name).getBaseSubfield().getResultsList().size() > 0)
            return getSubfieldByName(name).getBaseSubfield().getResultsList().get(getSubfieldByName(name)
                .getBaseSubfield().getResultsList().size() - 1);
        else
            return null;
    }

    // **************************************** end ************************************************
}

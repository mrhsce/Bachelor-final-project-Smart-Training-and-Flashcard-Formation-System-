package com.iust.staf.helper.storage.database.models.word;


import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Word {

    // ************************************* Constants *********************************************

    public static final int WORD_NOT_STARTED = 0;
    public static final int WORD_BEING_STUDIED = 1;
    public static final int WORD_BEING_STUDIED_PENDING = 2;
    public static final int WORD_FINISHED = 3;

    // ***************************************** Variables *****************************************

    private RealmWord realmWord;

    // **************************************** Constructors ***************************************

    public Word(RealmWord realmWord) {
        this.realmWord = realmWord;
    }

    public Word(String title, String englishDescription, String link, String persianDescription,
                String linkPersian, String englishDescriptionLong, String subFieldName, Date date) {
        this.realmWord = new RealmWord(title, englishDescription, link, persianDescription, linkPersian,
                englishDescriptionLong, subFieldName, 0, 0, date);
    }

    public Word(String title, String englishDescription, String link, String persianDescription,
                String linkPersian, String englishDescriptionLong, String subFieldName) {
        this.realmWord = new RealmWord(title, englishDescription, link, persianDescription, linkPersian,
                englishDescriptionLong, subFieldName, 0, 0, getCurrentDate());
    }

    public Word(String title, String englishDescription, String link, String englishDescriptionLong, String subFieldName) {
        this.realmWord = new RealmWord(title, englishDescription, link, "", "",
                englishDescriptionLong, subFieldName, 0, 0, getCurrentDate());
    }

    public Word(String title, String englishDescription, String link, String subFieldName) {
        this.realmWord = new RealmWord(title, englishDescription, link, "", "",
                "", subFieldName, 0, 0, getCurrentDate());
    }

    public Word(String title, String englishDescription, String subFieldName) {
        this.realmWord = new RealmWord(title, englishDescription, "", "", "",
                "", subFieldName, 0, 0, getCurrentDate());
    }

    // ****************************************** Helper *******************************************

    private Date getCurrentDate() {
        DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        Date today = new Date();
        try{
            return formatter.parse(formatter.format(today));
        }
        catch (ParseException e){
            e.printStackTrace();
            return today;
        }
    }

    // ****************************************** Getters ******************************************

    public RealmWord getBaseWord() {
        return realmWord;
    }

    // ******************************************** End ********************************************
}

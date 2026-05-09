package com.iust.staf.helper.storage.database.models.word;

import android.support.annotation.Nullable;

import java.util.Date;

import io.realm.RealmObject;


public class RealmWord extends RealmObject {

    // ***************************************** Variables *****************************************

    private String title;
    private String englishDescription;
    private String link;
    private String persianDescription;
    private String linkPersian;
    private String englishDescriptionLong;


    private String subFieldName;

    private int level;   // Allowed value 1 to 5 and 0 and 6
    //TODO add constants for this
    private int state;   // 1:should be studied 2:pending 3:finished 0:not started

    private Date nextDate;

    // **************************************** Constructors ***************************************

    public RealmWord() {

    }

    public RealmWord(String title, String englishDescription, String link, String persianDescription,
                     String linkPersian, String englishDescriptionLong, String subFieldName, int level, int state, Date date) {
        this.title = title;
        this.englishDescription = englishDescription;
        this.link = link;
        this.persianDescription = persianDescription;
        this.linkPersian = linkPersian;
        this.englishDescription = englishDescription;
        this.englishDescriptionLong = englishDescriptionLong;
        this.level = level;
        this.state = state;
        this.nextDate = date;
        this.subFieldName = subFieldName;
    }

    // ****************************************** Getters ******************************************

    public String getTitle() {
        return title;
    }

    public String getEnglishDescription() {
        return englishDescription;
    }

    public String getLink() {
        return link;
    }

    public String getSubFieldName(){
        return subFieldName;
    }

    @Nullable
    public String getPersianDescription() {
        return persianDescription;
    }

    @Nullable
    public String getLinkPersian() {
        return linkPersian;
    }

    @Nullable
    public String getEnglishDescriptionLong() {
        return englishDescriptionLong;
    }

    public int getLevel() {
        return level;
    }

    public int getState() {
        return state;
    }

    public Date getNextDate() {
        return nextDate;
    }

    // ****************************************** Setters ******************************************

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSubFieldName(String subFieldName){
        this.subFieldName = subFieldName;
    }

    public void setEnglishDescription(String englishDescription) {
        this.englishDescription = englishDescription;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setPersianDescription(String persianDescription) {
        this.persianDescription = persianDescription;
    }

    public void setLinkPersian(String linkPersian) {
        this.linkPersian = linkPersian;
    }

    public void setEnglishDescriptionLong(String englishDescriptionLong) {
        this.englishDescriptionLong = englishDescriptionLong;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setNextDate(Date nextDate) {
        this.nextDate = nextDate;
    }

    // ******************************************** End ********************************************

}

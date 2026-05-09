package com.iust.staf.helper.storage.database.models.field;


import com.iust.staf.helper.storage.database.models.subfield.RealmSubfield;

import io.realm.RealmList;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class RealmField extends RealmObject {

    // ***************************************** Variables *****************************************

    @PrimaryKey
    private String title;
    private String persianTitle;
    private RealmList<RealmSubfield> subfieldsList;

    // **************************************** Constructors ***************************************

    public RealmField() {

    }

    public RealmField(String title, String persianTitle,RealmList<RealmSubfield> subfieldsList) {
        this.title = title;
        this.persianTitle = persianTitle;
        this.subfieldsList = subfieldsList;
    }

    // ****************************************** Getters ******************************************

    public String getTitle() {
        return title;
    }

    public String getPersianTitle() {
        return persianTitle;
    }

    public RealmList<RealmSubfield> getSubfieldsList() {
        return subfieldsList;
    }

    // ****************************************** Setters ******************************************

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPersianTitle(String persianTitle) {
        this.persianTitle = persianTitle;
    }

    public void setSubfieldsList(RealmList<RealmSubfield> subfieldsList) {
        this.subfieldsList = subfieldsList;
    }

    // ******************************************** End ********************************************

}

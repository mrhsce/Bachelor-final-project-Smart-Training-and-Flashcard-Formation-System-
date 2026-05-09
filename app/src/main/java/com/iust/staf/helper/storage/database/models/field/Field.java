package com.iust.staf.helper.storage.database.models.field;


import com.iust.staf.helper.storage.database.models.subfield.RealmSubfield;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;

import java.util.ArrayList;

import io.realm.RealmList;

public class Field {

    // ***************************************** Variables *****************************************

    private RealmField realmField;

    // **************************************** Constructors ***************************************

    public Field(RealmField realmField) {
        this.realmField = realmField;
    }

    public Field(String title, String persianTitle,RealmList<RealmSubfield> subfieldsList) {
        this.realmField = new RealmField(title, persianTitle, subfieldsList);
    }

    public Field(String title, String persianTitle, ArrayList<Subfield> subfieldsList) {
        RealmList<RealmSubfield> realmSubfields = new RealmList<>();
        for (Subfield subfield : subfieldsList) {
            realmSubfields.add(subfield.getBaseSubfield());
        }
        this.realmField = new RealmField(title, persianTitle,realmSubfields);
    }

    public Field(String title, String persianTitle) {
        this.realmField = new RealmField(title, persianTitle, new RealmList<RealmSubfield>());
    }

    // ****************************************** Helper *******************************************


    // ****************************************** Getters ******************************************

    public RealmField getBaseField() {
        return realmField;
    }

    // ******************************************** End ********************************************


}

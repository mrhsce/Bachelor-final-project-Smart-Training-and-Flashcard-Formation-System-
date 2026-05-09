package com.iust.staf.helper.storage.database.controler;

import com.iust.staf.helper.storage.database.models.field.RealmField;
import com.iust.staf.helper.storage.database.models.subfield.RealmSubfield;
import com.iust.staf.helper.storage.database.models.testResult.RealmTestResult;
import com.iust.staf.helper.storage.database.models.word.RealmWord;
import com.iust.staf.helper.simple.Helper;

import io.realm.Realm;
import io.realm.RealmConfiguration;
import io.realm.annotations.RealmModule;

public class Db {

    // ***************************************** Constants *****************************************

    private static final String DB_NAME = "mainDB";

    // ***************************************** Variables *****************************************

    private static Realm realm;

    // **************************************** Getters ********************************************

    public static Realm getDB() {
        if (realm != null)
            return realm;
        realm = createRealmDB(DB_NAME);
        return realm;
    }

    // ************************************** Create Database **************************************

    public static Realm createRealmDB(String databaseName) {
        Realm.init(Helper.getContext());
        RealmConfiguration configuration =
                new RealmConfiguration.Builder()
                        .name(databaseName)
                        .modules(new MainRealmModule())
                        .build();
        Realm realm;
        try {
            realm = Realm.getInstance(configuration);
        } catch (Exception e) {
            Realm.deleteRealm(configuration);
            realm = Realm.getInstance(configuration);
        }
        return realm;
    }

    // **************************************** Realm Module ***************************************

    @RealmModule(library = true, classes = {RealmField.class, RealmSubfield.class, RealmWord.class,
            RealmTestResult.class})
    public static class MainRealmModule {
    }

    // ******************************************** End ********************************************


}

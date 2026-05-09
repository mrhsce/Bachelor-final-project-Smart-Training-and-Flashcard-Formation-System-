package com.iust.staf.main.view.activitys;

import android.os.Bundle;
import android.os.Handler;
import com.iust.staf.R;
import com.iust.staf.helper.simple.MessageHelper;
import com.iust.staf.helper.storage.AssetHelper;
import com.iust.staf.helper.simple.Helper;
import com.iust.staf.helper.UI.pages.Page;
import com.iust.staf.helper.simple.JsonParser;
import com.iust.staf.helper.storage.SimpleDB;
import com.iust.staf.helper.storage.database.controler.Db;
import com.iust.staf.helper.storage.database.models.field.RealmField;
import com.iust.staf.helper.storage.database.models.subfield.RealmSubfield;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;
import com.iust.staf.main.Tags;

public class SplashScreen extends Page {

    // ****************************************** constants ****************************************

    private final String IS_FIELDS_AND_SUBFIELD_IMPORETD = "f&fImport";

    private final int SPLASH_DISPLAY_LENGTH = 1000;

    // ****************************************** overrides ****************************************

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_splash_screen);
        super.onCreate(savedInstanceState);

        new Handler().postDelayed(new Runnable(){
            @Override
            public void run() {
                Helper.StartIntentActivity(MainActivity.class);
                finish();
            }
        }, SPLASH_DISPLAY_LENGTH);

        importFieldsAndSubfields();
    }

    // *************************************** helper functions ************************************

    private void importFieldsAndSubfields(){
        if (!SimpleDB.getBoolean(IS_FIELDS_AND_SUBFIELD_IMPORETD, false)){
            if (JsonParser.createFieldAndSubfieldsFromJson(AssetHelper.readAssetResourceAsString(
                    Tags.FIELD_NAMES_IN_ASSETS)))
                SimpleDB.putBoolean(IS_FIELDS_AND_SUBFIELD_IMPORETD, true);
            MessageHelper.Log("The fields and sub-fields has been imported");
        }
        MessageHelper.Log("the number of fields is: " + Db.getDB().where(RealmField.class).findAll().size());
        MessageHelper.Log("the number of sub-fields is: " + Db.getDB().where(RealmSubfield.class).findAll().size());
    }

    // *********************************************** End *****************************************

}

package com.iust.staf.main.controler;

import android.app.Application;

import com.iust.staf.helper.simple.Helper;
import com.iust.staf.helper.simple.LanguageHelper;


public class StafApplication extends Application {

    // ******************************************* Start *******************************************

    @Override
    public void onCreate() {
        Helper.init(this);
        LanguageHelper.MakeLanguageFa(getBaseContext());

        super.onCreate();
    }

    // ******************************************** End ********************************************

}

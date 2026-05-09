package com.iust.staf.helper.simple;

import android.content.Context;
import android.content.res.Configuration;
import android.view.Gravity;

import java.util.Locale;

public class LanguageHelper {

    public static int mGravity = Gravity.RIGHT;

    // ***************************************** Functions *****************************************

    public static boolean isRTL() {
        String locale = Helper.getContext().getResources().getConfiguration().locale.getLanguage();
        if (locale.equals("fa") || locale.equals("ar"))
            return true;

        return false;
    }

    public static String getStringLang() {
        return Helper.getContext().getResources().getConfiguration().locale.getLanguage();
    }

    public static void MakeLanguageFa(Context baseContext) {
        MakeLanguage(baseContext, "fa");
    }

    public static void MakeLanguageEn(Context baseContext) {
        mGravity = Gravity.LEFT;
        MakeLanguage(baseContext, "en");
    }

    public static void MakeLanguageAr(Context baseContext) {
        MakeLanguage(baseContext, "ar");
    }

    private static void MakeLanguage(Context baseContext, String lan) {
        Locale locale = new Locale(lan);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale = locale;
        baseContext.getResources().updateConfiguration(config,
                baseContext.getResources().getDisplayMetrics());
    }

    // ******************************************** End ********************************************

}

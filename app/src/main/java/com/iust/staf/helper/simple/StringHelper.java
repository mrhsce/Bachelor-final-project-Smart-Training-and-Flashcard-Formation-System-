package com.iust.staf.helper.simple;

import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Gravity;

import java.util.Locale;

public class StringHelper {

    // ****************************************** Convert ******************************************

    public static String convertNumberFaToEn(String s) {
        String en[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"};
        String fa[] = {"۱", "۲", "۳", "۴", "۵", "۶", "۷", "۸", "۹", "۰"};

        for (int i = 0; i < en.length; i++)
            s = s.replaceAll(fa[i], en[i]);
        return s;
    }

    public static String convertNumberEnToFa(String s) {
        String en[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"};
        String fa[] = {"۱", "۲", "۳", "۴", "۵", "۶", "۷", "۸", "۹", "۰"};

        for (int i = 0; i < en.length; i++)
            s = s.replaceAll(en[i], fa[i]);
        return s;
    }

    public static String convertNumber(String content) {

        if (LanguageHelper.isRTL())
            return convertNumberEnToFa(content);
        else
            return convertNumberFaToEn(content);
    }

    public static String convertNumber(String content, String lang) {

        if (lang.equals("fa"))
            return convertNumberEnToFa(content);
        else
            return convertNumberFaToEn(content);
    }

    public static String convertNumberByContent(String content) {

        if (isEnglish(content))
            return convertNumberFaToEn(content);
        else
            return convertNumberEnToFa(content);
    }

    // ****************************************** Helper *******************************************

    public static String getString(int id, String lang)
    {
        Resources standardResources = Helper.getContext().getResources();
        AssetManager assets = standardResources.getAssets();
        DisplayMetrics metrics = standardResources.getDisplayMetrics();
        Configuration config = new Configuration(standardResources.getConfiguration());
        config.locale = new Locale(lang);
        Resources defaultResources = new Resources(assets, metrics, config);
        return defaultResources.getString(id);
    }

    public static boolean isEnglish(String s) {
        if (s == null)
            return false;

        char enChars[] = {
                'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
                'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
                'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
                'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
        };

        char whiteList[] = {
                ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '_', '-',
                '+', '=', '^', '%', '*', '$', '#', '@', '!', '(', ')', '\n'};

        int enCount = 0, nEnCount = s.length();

        for (int i = 0; i < s.length(); i++) {
            for (char en : enChars)
                if (en == s.charAt(i)) {
                    enCount++;
                    break;
                }

            for (char wh : whiteList)
                if (wh == s.charAt(i)) {
                    nEnCount--;
                    break;
                }
        }

        return (enCount > nEnCount / 2);
    }

    public static String limitText(String s, int len) {
        s = s.replaceAll("\n", " ");

        if (s.length() > len) {
            String out = s.substring(0, len);
            if (s.charAt(len) != ' ' && out.lastIndexOf(' ') != -1)
                out = out.substring(0, out.lastIndexOf(' '));
            s = out + " ...";
        }

        return s;
    }

    // ****************************************** Gravity ******************************************

    public static int getGravity() {
        if (LanguageHelper.isRTL())
            return Gravity.RIGHT;
        else
            return Gravity.LEFT;
    }

    public static int getGravityByLang(String lang)
    {
        if (lang.equals("en"))
            return Gravity.LEFT;
        else
            return Gravity.RIGHT;
    }

    // ******************************************** End ********************************************

}

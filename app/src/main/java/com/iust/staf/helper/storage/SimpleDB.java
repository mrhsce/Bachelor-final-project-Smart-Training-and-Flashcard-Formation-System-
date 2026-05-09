package com.iust.staf.helper.storage;

import android.content.Context;
import android.content.SharedPreferences;

import com.iust.staf.helper.simple.Helper;

public class SimpleDB {

    // ************************************** Preferences Name *************************************

    private static final String PREFERENCES_NAME = "simpleDb";

    // **************************************** Preferences ****************************************

    public static SharedPreferences getPreferences() {
        return getPreferences(PREFERENCES_NAME);
    }

    public static SharedPreferences getPreferences(String name) {
        return Helper.getContext().getSharedPreferences(name, Context.MODE_PRIVATE);
    }

    // ************************************* Clear Preferences *************************************

    public static void clearPreferences() {
        getPreferences().edit().clear().commit();
    }

    public static void clearPreferences(String name) {
        getPreferences(name).edit().clear().commit();
    }

    // ************************************ Contains Preferences ***********************************

    public static boolean contains(String key) {
        return getPreferences().contains(key);
    }

    public static boolean contains(String name, String key) {
        return getPreferences(name).contains(key);
    }

    // ************************************** String Functions *************************************

    public static void putString(String name, String value) {
        getPreferences().edit().putString(name, value).commit();
    }

    public static void putString(String preferencesName, String name, String value) {
        getPreferences(preferencesName).edit().putString(name, value).commit();
    }

    // ************************************** String Functions *************************************

    public static String getString(String name, String defaultValue) {
        return getPreferences().getString(name, defaultValue);
    }

    public static String getString(String preferencesName, String name, String defaultValue) {
        return getPreferences(preferencesName).getString(name, defaultValue);
    }

    // *************************************** Long Functions **************************************

    public static void putLong(String name, Long value) {
        getPreferences().edit().putLong(name, value).commit();
    }

    public static void putLong(String preferencesName, String name, Long value) {
        getPreferences(preferencesName).edit().putLong(name, value).commit();
    }

    // *************************************** Long Functions **************************************

    public static Long getLong(String name, Long defaultValue) {
        return getPreferences().getLong(name, defaultValue);
    }

    public static Long getLong(String preferencesName, String name, Long defaultValue) {
        return getPreferences(preferencesName).getLong(name, defaultValue);
    }

    // *************************************** Float Functions *************************************

    public static void putFloat(String name, Float value) {
        getPreferences().edit().putFloat(name, value).commit();
    }

    public static void putFloat(String preferencesName, String name, Float value) {
        getPreferences(preferencesName).edit().putFloat(name, value).commit();
    }

    // *************************************** Float Functions *************************************

    public static Float getFloat(String name, Float defaultValue) {
        return getPreferences().getFloat(name, defaultValue);
    }

    public static Float getFloat(String preferencesName, String name, Float defaultValue) {
        return getPreferences(preferencesName).getFloat(name, defaultValue);
    }

    // ************************************** Integer Functions ************************************

    public static void putInteger(String name, Integer value) {
        getPreferences().edit().putInt(name, value).commit();
    }

    public static void putInteger(String preferencesName, String name, Integer value) {
        getPreferences(preferencesName).edit().putInt(name, value).commit();
    }

    // ************************************** Integer Functions ************************************

    public static Integer getInteger(String name, Integer defaultValue) {
        return getPreferences().getInt(name, defaultValue);
    }

    public static Integer getInteger(String preferencesName, String name, Integer defaultValue) {
        return getPreferences(preferencesName).getInt(name, defaultValue);
    }

    // ************************************** Boolean Functions ************************************

    public static void putBoolean(String name, Boolean value) {
        getPreferences().edit().putBoolean(name, value).commit();
    }

    public static void putBoolean(String preferencesName, String name, Boolean value) {
        getPreferences(preferencesName).edit().putBoolean(name, value).commit();
    }

    // ************************************** Boolean Functions ************************************

    public static Boolean getBoolean(String name, Boolean defaultValue) {
        return getPreferences().getBoolean(name, defaultValue);
    }

    public static Boolean getBoolean(String preferencesName, String name, Boolean defaultValue) {
        return getPreferences(preferencesName).getBoolean(name, defaultValue);
    }

    // ******************************************** End ********************************************

}

package com.iust.staf.helper.simple;

import java.util.Hashtable;
import android.content.Context;
import android.graphics.Typeface;

public class FontCache {

    // ******************************************* Start *******************************************

    private static Hashtable<String, Typeface> fontCache = new Hashtable<>();

    public static Typeface get(String name, Context context) {
        Typeface tf = fontCache.get(name);
        if(tf == null) {
            try {
                tf = Typeface.createFromAsset(context.getAssets(), name);
            }
            catch (Exception e) {
                return null;
            }
            fontCache.put(name, tf);
        }
        return tf;
    }

    // ******************************************** End ********************************************
}
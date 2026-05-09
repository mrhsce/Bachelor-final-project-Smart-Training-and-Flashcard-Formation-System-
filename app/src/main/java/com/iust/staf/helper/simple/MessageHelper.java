package com.iust.staf.helper.simple;

import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import com.iust.staf.helper.UI.GUI;


@SuppressWarnings("unused")
public class MessageHelper {

    // *************************************** Configuration ***************************************

    private static final boolean debugMode = true;

    // *************************************** Toast ***************************************

    private static Toast endToast = null;

    public static void cancelMessage() {
        if (endToast != null)
            endToast.cancel();
    }

    public static void showMessage(String text) {
        showMessage(text, Toast.LENGTH_LONG);
    }

    public static void showMessage(String text, int duration) {
        cancelMessage();
        Toast toast = new Toast(Helper.getContext());

        int padding = Helper.DTP(9);
        TextView view = GUI.createTextView(text, GUI.WRAP, GUI.WRAP,
                14.5, GUI.iranSharp, 0xFFFFFFFF, GUI.CENTER);
        view.setMaxWidth(Math.min(Helper.DTP(400), Device.getScreenWidth() * 9 / 10));
        view.setPadding(padding * 3 / 2, padding, padding * 3 / 2, padding * 5 / 4);
        toast.setView(view);

        toast.setDuration(duration);
        endToast = toast;
        toast.show();
    }

    // ******************************************** Log ********************************************

    public static void Log(String message) {
        if (debugMode)
            Log.d("myLog", message);
    }

    public static void Log(String tag, String message) {
        if (debugMode)
            Log.d(tag, message);
    }

    // ******************************************* Error *******************************************

    public static void Error(String message) {
        if (debugMode)
            Log.wtf("myLog", message);
    }

    public static void Error(String tag, String message) {
        if (debugMode)
            Log.wtf(tag, message);
    }

    // ******************************************** End ********************************************

}

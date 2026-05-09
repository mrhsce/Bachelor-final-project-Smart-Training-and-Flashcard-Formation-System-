package com.iust.staf.helper.simple;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.view.WindowManager;

public class Device {

    // ****************************************** Variables ****************************************

    public final static String SMALL = "small";
    public final static String LARGE = "large";
    public final static String MEDIUM = "medium";

    public final static String PHONE = "phone";
    public final static String TABLET = "tablet";

    // **************************************** Android Info ***************************************

    public static int getSDK() {
        return Build.VERSION.SDK_INT;
    }

    // **************************************** Display Type ***************************************

    public static boolean isTablet() {
        return TABLET.equals(getDeviceType());
    }

    public static String getDeviceSize() {
        int screenLayout = Helper.getContext().getResources().getConfiguration().screenLayout;

        //Determine screen size
        if ((screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK) == Configuration.SCREENLAYOUT_SIZE_XLARGE)
            return LARGE;
        if ((screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK) == Configuration.SCREENLAYOUT_SIZE_LARGE)
            return MEDIUM;
        if ((screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK) == Configuration.SCREENLAYOUT_SIZE_NORMAL)
            return SMALL;
        if ((screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK) == Configuration.SCREENLAYOUT_SIZE_SMALL)
            return SMALL;
        return "";
    }

    public static String getDeviceType() {
        return (LARGE.equals(getDeviceSize()) || MEDIUM.equals(getDeviceSize())) ? TABLET : PHONE;
    }

    // ***************************************** Screen Info ***************************************

    public static int getScreenWidth() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;

        // context base version
        /*
        WindowManager wm = (WindowManager) Helper.getContext().getSystemService(Context.WINDOW_SERVICE);
        Display display = wm.getDefaultDisplay();

        if (Helper.getSDK() >= Build.VERSION_CODES.HONEYCOMB_MR2) {
            Point size = new Point();
            display.getSize(size);
            return size.x;
        } else {
            return display.getWidth();
        }
        */
    }

    public static int getScreenHeight() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;

        // context base version
        /*
        WindowManager wm = (WindowManager) Helper.getContext().getSystemService(Context.WINDOW_SERVICE);
        Display display = wm.getDefaultDisplay();

        if (Helper.getSDK() >= Build.VERSION_CODES.HONEYCOMB_MR2) {
            Point size = new Point();
            display.getSize(size);
            return size.y;
        } else {
            return display.getHeight();
        }
        */
    }

    public static int getScreenRotation() {
        return ((WindowManager) Helper.getContext().getSystemService(Context.WINDOW_SERVICE)).getDefaultDisplay().getRotation();
    }

    public static boolean isLandscapeMode() {
        return getScreenHeight() < getScreenWidth();
    }

    // ************************************** Check Connection *************************************

    public static boolean isNetworkConnectionAvailable() {
        ConnectivityManager cm = (ConnectivityManager) Helper.getContext()
                .getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = cm.getActiveNetworkInfo();
        return networkInfo != null && networkInfo.isConnected();
    }

    public static boolean isNetworkConnectionAvailableByMessage() {
        if (!isNetworkConnectionAvailable()) {
            MessageHelper.showMessage("not connected");
            return false;
        }
        return true;
    }

    // ******************************************** End ********************************************

}

package com.iust.staf.helper.simple;


import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.widget.Toast;

import com.iust.staf.R;

import java.io.File;

public class Helper {

    // ***************************************** Variables *****************************************

    public static Context context;

    // ***************************************** Initialize ****************************************

    public static Context getContext() {
        return context;
    }

    public static void init(Context context) {
        Helper.context = context;
    }

    public static void StartIntentActivity(Class<?> c) {
        context.startActivity(new Intent(context, c));
    }

    public static void ActionShareApk() {
        PackageManager pm = context.getPackageManager();
        String uri = null;

        for (ApplicationInfo app : pm.getInstalledApplications(0)) {
            if (!((app.flags & ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) == 1))
                if (!((app.flags & ApplicationInfo.FLAG_SYSTEM) == 1)) {
                    uri = app.sourceDir;
                    if (uri.contains(context.getPackageName()))
                        break;
                }
        }

        Toast.makeText(context, R.string.slide_share_message_toast, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_SEND);
        intent.setType("application/*");
        intent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(new File(uri)));
        context.startActivity(intent);
    }

    // **************************************** Device Info ****************************************

    public static float PTD(final int px) {
        return px / Resources.getSystem().getDisplayMetrics().density;
    }

    public static int DTP(final double dp) {
        return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
    }

    // ******************************************** End ********************************************


}

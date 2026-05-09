package com.iust.staf.helper.storage;


import com.iust.staf.helper.simple.Helper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AssetHelper {

    public static String readAssetResourceAsString(String resName) {
        BufferedReader reader = null;
        StringBuilder returnString = new StringBuilder();
        try {
            reader = new BufferedReader(
                    new InputStreamReader(Helper.getContext().getAssets().open(resName), "UTF-8"));
            String line;
            while ((line = reader.readLine()) != null) {
                //line += T.LINE_BREAK;
                returnString.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return returnString.toString();
    }

}

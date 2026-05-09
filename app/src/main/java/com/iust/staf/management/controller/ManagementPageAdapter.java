package com.iust.staf.management.controller;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;

import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.main.Tags;
import com.iust.staf.management.view.FieldTab;

import java.util.ArrayList;

public class ManagementPageAdapter extends FragmentStatePagerAdapter {

    // ***************************************** Variables *****************************************

    int mNumOfTabs;
    ArrayList<String> fields;

    // *************************************** Constructors ****************************************

    public ManagementPageAdapter(FragmentManager fm, int NumOfTabs) {
        super(fm);
        this.mNumOfTabs = NumOfTabs;
        this.fields = DbQueryHelper.getAllFieldsNames();
    }

    // ***************************************** Override ******************************************

    @Override
    public Fragment getItem(int position) {
        FieldTab tab = new FieldTab();
        Bundle bundle = new Bundle();
        bundle.putString(Tags.FIELD_NAME, fields.get(position));
        tab.setArguments(bundle);
        return tab;
    }

    @Override
    public int getCount() {
        return mNumOfTabs;
    }

    // ******************************************** End ********************************************
}
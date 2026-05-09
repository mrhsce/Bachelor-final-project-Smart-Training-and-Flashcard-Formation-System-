package com.iust.staf.management.view;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;

import com.iust.staf.R;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.main.Tags;
import com.iust.staf.management.controller.ManagementExpandableListAdapter;

public class FieldTab extends Fragment {

    String fieldName;
    ManagementExpandableListAdapter expandableListAdapter;
    ExpandableListView list;

    // ****************************************** Override *****************************************

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.management_field_tab, container, false);

        fieldName = getArguments().getString(Tags.FIELD_NAME);

        initGUI(inflater, v);

        return v;
    }

    @Override
    public void onResume() {
        super.onResume();

    }

    // ******************************************** GUI ********************************************

    private void initGUI(LayoutInflater inflater, View v) {
        list = (ExpandableListView) v.findViewById(R.id.managementExpandableListView);
        expandableListAdapter = new ManagementExpandableListAdapter(inflater, DbQueryHelper.
                getAllSubfieldsOfField(fieldName));
        list.setAdapter(expandableListAdapter);
    }

    // ******************************************** End ********************************************
}

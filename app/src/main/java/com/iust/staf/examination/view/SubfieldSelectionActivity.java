package com.iust.staf.examination.view;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.TextView;

import com.iust.staf.R;
import com.iust.staf.examination.controler.ExaminationExpandableListAdapter;
import com.iust.staf.helper.UI.pages.SimplePage;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class SubfieldSelectionActivity extends SimplePage {

    // ************************************* variables *********************************************

    FloatingActionButton saveButton;
    TextView labelTextView;
    ExpandableListView expandableListView;
    ExaminationExpandableListAdapter expandableListAdapter;
    ArrayList<String> fieldNamesList;
    HashMap<String, ArrayList<String>> fieldsSubfieldsHashmap;
    HashMap<String, Integer> subfieldStatusHashmap;

    // ************************************* overrides *********************************************

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_subfield_selection);
        super.onCreate(savedInstanceState);
        iniContentLists();
        initGui();
    }

    // ************************************* initializer *******************************************

    private void initGui() {
        setToolbarTitle("شروع آموزش");

        expandableListView = (ExpandableListView) findViewById(R.id.expandableListView);
        expandableListAdapter = new ExaminationExpandableListAdapter(this, fieldNamesList,
                fieldsSubfieldsHashmap, subfieldStatusHashmap);
        saveButton = (FloatingActionButton) findViewById(R.id.fabSaveSubfields);
        labelTextView = (TextView) findViewById(R.id.fieldsListTextView);

        expandableListView.setAdapter(expandableListAdapter);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                importWordsInsideSubfields();
                finalizer();
            }
        });
    }

    private void iniContentLists() {
        fieldsSubfieldsHashmap = new HashMap<>();
        subfieldStatusHashmap = new HashMap<>();
        fieldNamesList = DbQueryHelper.getAllFieldsNames();
        for (String fieldName : fieldNamesList) {
            ArrayList<String> subfields = DbQueryHelper.getAllSubfieldsNamesOfField(fieldName);
            fieldsSubfieldsHashmap.put(fieldName, subfields);
            for (String subfieldName : subfields) {
                subfieldStatusHashmap.put(subfieldName, DbQueryHelper.getSubfieldState(subfieldName));
            }
        }
    }

    // ***************************************** helper ********************************************

    private void importWordsInsideSubfields() {
        for (String subfield : expandableListAdapter.getSelectionResults()) {
            DbQueryHelper.getSubfieldByName(subfield).fillSubfieldWithWordsFromJson();

        }
    }

    private void finalizer() {
        Intent intent = new Intent(SubfieldSelectionActivity.this, ExaminatorActivity.class);
        intent.putExtra("subfields", expandableListAdapter.getSelectionResults());
        SubfieldSelectionActivity.this.startActivity(intent);
        SubfieldSelectionActivity.this.finish();
    }

    private void checkAndNotify() {

    }

    // **************************************** end ************************************************

}

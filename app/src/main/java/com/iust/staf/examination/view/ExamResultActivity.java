package com.iust.staf.examination.view;

import android.os.Bundle;
import android.widget.ListView;

import com.iust.staf.R;
import com.iust.staf.examination.controler.ResultsListAdapter;
import com.iust.staf.helper.UI.pages.SimplePage;

import java.util.ArrayList;

public class ExamResultActivity extends SimplePage {

    // ************************************* variables *********************************************

    ArrayList<String> subfieldList;
    ResultsListAdapter listAdapter;
    ListView listView;

    // ************************************* overrides *********************************************

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_exam_result);
        super.onCreate(savedInstanceState);

        initializer();
    }

    // ************************************* initializer *******************************************

    private void initializer() {
        subfieldList = getIntent().getStringArrayListExtra("subfields");
        initGui();
    }

    private void initGui() {
        setToolbarTitle("نتایج آزمون");
        listView = (ListView) findViewById(R.id.resultsListView);
        listAdapter = new ResultsListAdapter(this, subfieldList);
        listView.setAdapter(listAdapter);
    }

    // **************************************** end ************************************************

}

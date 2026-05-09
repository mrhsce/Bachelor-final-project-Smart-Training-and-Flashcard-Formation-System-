package com.iust.staf.examination.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import com.iust.staf.R;
import com.iust.staf.examination.controler.ExamManager;
import com.iust.staf.helper.UI.pages.SimplePage;
import com.iust.staf.helper.storage.database.controler.DbManipulationHelper;
import com.iust.staf.helper.storage.database.models.testResult.TestResult;

import java.util.ArrayList;

public class ExaminatorActivity extends SimplePage {

    // ************************************* variables *********************************************

    ArrayList<String> subfieldList, finishedSubfieldsList;
    Integer currentSubfield;
    ExamManager examManager;
    LinearLayout examView;

    // ************************************* overrides *********************************************

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_examinator);
        super.onCreate(savedInstanceState);

        initializer();
    }

    // ************************************* initializer *******************************************

    private void initializer() {
        initGui();
        subfieldList = getIntent().getStringArrayListExtra("subfields");
        finishedSubfieldsList = new ArrayList<>();
        currentSubfield = 0;
        examManager = new ExamManager(this, examView);
        takeAnExam();
    }

    private void initGui() {
        setToolbarTitle("آزمون");
        examView = (LinearLayout) findViewById(R.id.examLinearLayout);
    }

    // ***************************** examManager handlers ******************************************

    private void takeAnExam() {
        if (currentSubfield >= subfieldList.size()) {
            finishAndShowResults();
        } else {
            examManager.examDeclaration(subfieldList.get(currentSubfield));
        }
    }

    public void recieveExamResults(TestResult testResult) {
        if (testResult != null) {
            finishedSubfieldsList.add(subfieldList.get(currentSubfield));
            testResult.saveToDb();
            DbManipulationHelper.addTestResultToSubfield(subfieldList.get(currentSubfield), testResult);
        }
        currentSubfield++;
        takeAnExam();
    }

    // *************************************** finishers *******************************************

    private void finishAndShowResults() {
        Intent intent = new Intent(this, ExamResultActivity.class);
        intent.putExtra("subfields", finishedSubfieldsList);
        startActivity(intent);
        this.finish();
    }

    // **************************************** end ************************************************

}

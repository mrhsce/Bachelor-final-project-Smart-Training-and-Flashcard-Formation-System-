package com.iust.staf.examination.controler;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.iust.staf.R;
import com.iust.staf.helper.UI.widgets.MyButton;
import com.iust.staf.helper.UI.widgets.MyTextView;
import com.iust.staf.helper.simple.Helper;
import com.iust.staf.helper.simple.MessageHelper;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.helper.storage.database.models.testResult.TestResult;
import com.iust.staf.main.view.WidgetProvider;

import java.util.ArrayList;

public class ResultsListAdapter extends BaseAdapter {

    // ******************************************** Variables **************************************

    Context context;
    LayoutInflater inflater;
    ArrayList<String> subfields;
    ArrayList<TestResult> testResults;

    // ******************************************** Overrides **************************************

    public ResultsListAdapter(Context context, ArrayList<String> subfields) {
        this.context = context;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.subfields = subfields;
        testResults = new ArrayList<>();
        for (String subfield : subfields) {
            testResults.add(DbQueryHelper.getTheLatestTestResultsOfSubfield(subfield));
        }
    }

    public int getCount() {
        return subfields.size();
    }

    public Object getItem(int position) {
        return null;
    }

    public long getItemId(int position) {
        return 0;
    }

    public View getView(final int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.exam_result_list_item, null);
        }

        MyTextView dateTextView = (MyTextView) convertView
                .findViewById(R.id.dateTextView);
        MyTextView percentageTextView = (MyTextView) convertView
                .findViewById(R.id.percentageTextView);
        MyTextView fieldTextView = (MyTextView) convertView
                .findViewById(R.id.fieldTextView);
        MyTextView subfieldTextView = (MyTextView) convertView
                .findViewById(R.id.subfieldTextView);

        MyTextView firstSelectionTextView = (MyTextView) convertView
                .findViewById(R.id.firstSelectionCountTextView);
        MyTextView secondSelectionTextView = (MyTextView) convertView
                .findViewById(R.id.secondSelectionCountTextView);
        MyTextView thirdSelectionTextView = (MyTextView) convertView
                .findViewById(R.id.thirdSelectionCountTextView);
        MyTextView fourthSelectionTextView = (MyTextView) convertView
                .findViewById(R.id.fourthSelectionCountTextView);

        MyTextView questionTextView = (MyTextView) convertView
                .findViewById(R.id.questionTextView);

        MyButton yesButton = (MyButton) convertView.findViewById(R.id.startSubfieldButton);
        MyButton noButton = (MyButton) convertView.findViewById(R.id.dontStartSubfieldButton);

        dateTextView.setText(testResults.get(position).getFormatedTime());
        percentageTextView.setText(testResults.get(position).getBaseTestResult().getResult() + "%");
        fieldTextView.setText(DbQueryHelper.getParentNameOfSubfield(subfields.get(position)));
        subfieldTextView.setText(DbQueryHelper.getRealNameOfSubfield(subfields.get(position)));
        firstSelectionTextView.setText("First selection count: " + testResults.get(position).
                getBaseTestResult().getAnswersCount1());
        secondSelectionTextView.setText("Second selection count: " + testResults.get(position).
                getBaseTestResult().getAnswersCount2());
        thirdSelectionTextView.setText("Third selection count: " + testResults.get(position).
                getBaseTestResult().getAnswersCount3());
        fourthSelectionTextView.setText("Fourth selection count: " + testResults.get(position).
                getBaseTestResult().getAnswersCount4());

        yesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DbQueryHelper.getSubfieldByName(subfields.get(position)).setBeingStudied();
                removeData(position);
            }
        });

        noButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                removeData(position);
            }
        });

        return convertView;
    }

    // ****************************************** helper *******************************************

    private void removeData(int position){
        MessageHelper.Log("Tha data has been removed: " + position);
        testResults.remove(position);
        subfields.remove(position);
        notifyDataSetChanged();
    }

    // ******************************************** End ********************************************

}

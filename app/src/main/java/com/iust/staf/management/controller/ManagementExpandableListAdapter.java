package com.iust.staf.management.controller;


import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;

import com.iust.staf.R;
import com.iust.staf.helper.UI.widgets.MyButton;
import com.iust.staf.helper.UI.widgets.MyTextView;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;

import java.util.ArrayList;

public class ManagementExpandableListAdapter extends BaseExpandableListAdapter {

    // ************************************* variables *********************************************

    LayoutInflater inflater;
    ArrayList<Subfield> subfieldsList;


    // ************************************* constructor *******************************************

    public ManagementExpandableListAdapter(LayoutInflater inflater, ArrayList<Subfield> subfieldsList) {
        this.inflater = inflater;
        this.subfieldsList = subfieldsList;
    }

    // ************************************* overrides *********************************************

    @Override
    public Object getChild(int listPosition, int expandedListPosition) {
        return this.subfieldsList.get(listPosition);
    }

    @Override
    public long getChildId(int listPosition, int expandedListPosition) {
        return expandedListPosition;
    }

    @Override
    public View getChildView(final int listPosition, final int expandedListPosition,
                             boolean isLastChild, View convertView, ViewGroup parent) {
        final Subfield subfield = (Subfield) getChild(listPosition, expandedListPosition);
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.management_list_item, null);
        }

        MyTextView wordCountTextView = (MyTextView) convertView.findViewById(R.id.wordCountTextView);
        MyTextView statusTextView = (MyTextView) convertView.findViewById(R.id.statusTextView);
        MyTextView generalProgressTextView = (MyTextView) convertView.findViewById(R.id.generalProgressTextView);
        MyTextView learntCardsTextView = (MyTextView) convertView.findViewById(R.id.learntCardsTextView);
        MyTextView beingLearntCardsTextView = (MyTextView) convertView.findViewById(R.id.beingLearntCardsTextView);
        MyTextView firstLevelCradsTextView = (MyTextView) convertView.findViewById(R.id.firstLevelCradsTextView);
        MyTextView secondLevelCradsTextView = (MyTextView) convertView.findViewById(R.id.secondLevelCradsTextView);
        MyTextView thirdSLevelCradsTextView = (MyTextView) convertView.findViewById(R.id.thirdSLevelCradsTextView);
        MyTextView fourthLevelCradsTextView = (MyTextView) convertView.findViewById(R.id.fourthLevelCradsTextView);
        MyTextView fifthLevelCradsTextView = (MyTextView) convertView.findViewById(R.id.fifthLevelCradsTextView);
        MyTextView dateTextView = (MyTextView) convertView.findViewById(R.id.dateTextView);
        MyTextView percentageTextView = (MyTextView) convertView.findViewById(R.id.percentageTextView);
        MyTextView firstSelectionCountTextView = (MyTextView) convertView.findViewById(R.id.firstSelectionCountTextView);
        MyTextView secondSelectionCountTextView = (MyTextView) convertView.findViewById(R.id.secondSelectionCountTextView);
        MyTextView thirdSelectionCountTextView = (MyTextView) convertView.findViewById(R.id.thirdSelectionCountTextView);
        MyTextView fourthSelectionCountTextView = (MyTextView) convertView.findViewById(R.id.fourthSelectionCountTextView);

        MyButton gotoPageButton = (MyButton) convertView.findViewById(R.id.gotoPageButton);
        MyButton examButton = (MyButton) convertView.findViewById(R.id.examButton);
        MyButton resetButton = (MyButton) convertView.findViewById(R.id.resetButton);

        //************************************* progress *******************************************

        Integer wordsCount = subfield.getWordCounts();
        Integer learningWordsCount = subfield.getBeingLearntCardCount();
        wordCountTextView.setText(wordsCount + "");
        statusTextView.setText(subfield.getState());
        generalProgressTextView.setText(subfield.getProgressPercentage() + "%");
        learntCardsTextView.setText(subfield.getLearntCardCount() + "/" + wordsCount);
        beingLearntCardsTextView.setText(learningWordsCount + "/" + wordsCount);

        firstLevelCradsTextView.setText("First level cards: " + subfield.getCountOfCardsWithLevel(1));
        secondLevelCradsTextView.setText("Second level cards: " + subfield.getCountOfCardsWithLevel(2));
        thirdSLevelCradsTextView.setText("Third level cards: " + subfield.getCountOfCardsWithLevel(3));
        fourthLevelCradsTextView.setText("Fourth level cards: " + subfield.getCountOfCardsWithLevel(4));
        fifthLevelCradsTextView.setText("Fifth level cards: " + subfield.getCountOfCardsWithLevel(5));

        //************************************ exam report *****************************************

        if(subfield.getLatestTestResult() != null) {
            dateTextView.setText(subfield.getLatestTestResult().getFormatedTime());
            percentageTextView.setText(subfield.getLatestTestResult().getBaseTestResult().getResult() + "%");

            firstSelectionCountTextView.setText("First selection count: " + subfield.getLatestTestResult().
                    getBaseTestResult().getAnswersCount1());
            secondSelectionCountTextView.setText("Second selection count: " + subfield.getLatestTestResult().
                    getBaseTestResult().getAnswersCount2());
            thirdSelectionCountTextView.setText("Third selection count: " + subfield.getLatestTestResult().
                    getBaseTestResult().getAnswersCount3());
            fourthSelectionCountTextView.setText("Fourth selection count: " + subfield.getLatestTestResult().
                    getBaseTestResult().getAnswersCount4());
        }
        else{
            dateTextView.setVisibility(View.GONE);
            percentageTextView.setVisibility(View.GONE);
            firstSelectionCountTextView.setVisibility(View.GONE);
            secondSelectionCountTextView.setVisibility(View.GONE);
            thirdSelectionCountTextView.setVisibility(View.GONE);
            fourthSelectionCountTextView.setVisibility(View.GONE);
        }

        //*************************************** button *******************************************

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subfield.reset();
            }
        });

        examButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        gotoPageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        return convertView;
    }

    @Override
    public int getChildrenCount(int listPosition) {
        return 1;
    }

    @Override
    public Object getGroup(int listPosition) {
        return this.subfieldsList.get(listPosition).getBaseSubfield().getTitle();
    }

    @Override
    public int getGroupCount() {
        return this.subfieldsList.size();
    }

    @Override
    public long getGroupId(int listPosition) {
        return listPosition;
    }

    @Override
    public View getGroupView(int listPosition, boolean isExpanded,
                             View convertView, ViewGroup parent) {
        String listTitle = (String) getGroup(listPosition);
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.management_list_header, null);
        }
        TextView listTitleTextView = (TextView) convertView
                .findViewById(R.id.listTitle);
        listTitleTextView.setTypeface(null, Typeface.BOLD);
        listTitleTextView.setText(DbQueryHelper.getRealNameOfSubfield(listTitle));
        return convertView;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public boolean isChildSelectable(int listPosition, int expandedListPosition) {
        return true;
    }

    // ******************************************** End ********************************************

}

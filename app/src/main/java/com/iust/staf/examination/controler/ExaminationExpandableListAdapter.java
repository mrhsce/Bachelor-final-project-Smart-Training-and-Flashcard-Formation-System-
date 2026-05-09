package com.iust.staf.examination.controler;


import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;

import com.iust.staf.R;
import com.iust.staf.helper.simple.MessageHelper;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;

import java.util.ArrayList;
import java.util.HashMap;

public class ExaminationExpandableListAdapter extends BaseExpandableListAdapter {

    // ************************************* variables *********************************************

    private Context context;
    private ArrayList<String> expandableListTitle;
    private HashMap<String, ArrayList<String>> expandableListDetail;
    HashMap<String, Integer> subfieldStatusHashmap;
    HashMap<String, Boolean> subfieldSelectionStatusHashmap;

    // ************************************* constructor *******************************************

    public ExaminationExpandableListAdapter(Context context, ArrayList<String> expandableListTitle,
                                            HashMap<String, ArrayList<String>> expandableListDetail,
                                            HashMap<String, Integer> subfieldStatusHashmap) {
        this.context = context;
        this.expandableListTitle = expandableListTitle;
        this.expandableListDetail = expandableListDetail;
        this.subfieldStatusHashmap = subfieldStatusHashmap;
        subfieldSelectionStatusHashmap = new HashMap<>();
        for (String subfieldName : this.subfieldStatusHashmap.keySet()) {
            subfieldSelectionStatusHashmap.put(subfieldName, false);
        }
    }

    // ************************************* overrides *********************************************

    @Override
    public Object getChild(int listPosition, int expandedListPosition) {
        return this.expandableListDetail.get(this.expandableListTitle.get(listPosition))
                .get(expandedListPosition);
    }

    @Override
    public long getChildId(int listPosition, int expandedListPosition) {
        return expandedListPosition;
    }

    @Override
    public View getChildView(final int listPosition, final int expandedListPosition,
                             boolean isLastChild, View convertView, ViewGroup parent) {
        final String subfieldName = (String) getChild(listPosition, expandedListPosition);
        if (convertView == null) {
            LayoutInflater layoutInflater = (LayoutInflater) this.context
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.examination_list_item, null);
        }
        TextView expandedListTitleTextView = (TextView) convertView
                .findViewById(R.id.expandedListItemTitleTextView);
        TextView expandedListItemStatusTextView = (TextView) convertView
                .findViewById(R.id.expandedListItemStatusTextView);
        CheckBox checkBox = (CheckBox) convertView.findViewById(R.id.expandedListItemCheckBox);

        expandedListTitleTextView.setText(DbQueryHelper.getRealNameOfSubfield(subfieldName));
        final Integer status = DbQueryHelper.getSubfieldState(subfieldName);

        switch (status) {
            case Subfield.SUBFIELD_NOT_STARTED:
                expandedListItemStatusTextView.setText("not started");
                break;
            case Subfield.SUBFIELD_BEING_STUDIED:
                expandedListItemStatusTextView.setText("being studied");
                break;
            case Subfield.SUBFIELD_FINISHED:
                expandedListItemStatusTextView.setText("finished");
                break;
            default:
                expandedListItemStatusTextView.setText("not started");
                break;
        }

        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                subfieldSelectionStatusHashmap.put(subfieldName, b);
                MessageHelper.Log("Subfield: " + subfieldName);
            }
        });
        checkBox.setChecked(subfieldSelectionStatusHashmap.get(subfieldName));

        return convertView;
    }

    @Override
    public int getChildrenCount(int listPosition) {
        return this.expandableListDetail.get(this.expandableListTitle.get(listPosition))
                .size();
    }

    @Override
    public Object getGroup(int listPosition) {
        return this.expandableListTitle.get(listPosition);
    }

    @Override
    public int getGroupCount() {
        return this.expandableListTitle.size();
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
            LayoutInflater layoutInflater = (LayoutInflater) this.context.
                    getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.examination_list_header, null);
        }
        TextView listTitleTextView = (TextView) convertView
                .findViewById(R.id.listTitle);
        listTitleTextView.setTypeface(null, Typeface.BOLD);
        listTitleTextView.setText(listTitle);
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

    // *************************************** helper **********************************************

    public ArrayList<String> getSelectionResults() {
        ArrayList<String> selectedSubfields = new ArrayList<>();
        for (String subfield : subfieldSelectionStatusHashmap.keySet()){
            if(subfieldSelectionStatusHashmap.get(subfield)){
                selectedSubfields.add(subfield);
            }
        }
        return selectedSubfields;
    }

}

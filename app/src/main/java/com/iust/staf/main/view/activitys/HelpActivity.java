package com.iust.staf.main.view.activitys;

import android.os.Bundle;

import com.iust.staf.R;
import com.iust.staf.helper.UI.pages.SimplePage;

public class HelpActivity extends SimplePage {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_help);
        super.onCreate(savedInstanceState);
        setToolbarTitle(R.string.slide_help);


    }
}

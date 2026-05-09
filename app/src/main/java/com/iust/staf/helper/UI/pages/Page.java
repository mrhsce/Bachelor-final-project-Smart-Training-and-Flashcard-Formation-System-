package com.iust.staf.helper.UI.pages;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.TextView;

import com.iust.staf.R;
import com.iust.staf.helper.simple.Helper;

public class Page extends AppCompatActivity {

    TextView ToolbarTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Helper.init(this);
        ToolbarTitle = (TextView) findViewById(R.id.toolbar_title);
    }

    protected void setToolbarTitle(String title) {
        ToolbarTitle.setText(title);
    }

    protected String getToolbarTitle() {
        return ToolbarTitle.getText().toString();
    }

    protected void setToolbarTitle(int titleId) {
        setToolbarTitle(getString(titleId));
    }

}

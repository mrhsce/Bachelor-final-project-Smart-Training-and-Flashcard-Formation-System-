package com.iust.staf.main.view.activitys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.iust.staf.R;
import com.iust.staf.examination.view.SubfieldSelectionActivity;
import com.iust.staf.helper.UI.pages.HomePage;
import com.iust.staf.helper.UI.widgets.MyButton;
import com.iust.staf.helper.simple.Helper;
import com.iust.staf.helper.simple.MessageHelper;
import com.iust.staf.management.view.EducationManagementActivity;


public class MainActivity extends HomePage {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_main);
        super.onCreate(savedInstanceState);
        setToolbarTitle(R.string.app_name);
        findViewById(R.id.ActionStartEduManagement).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Helper.StartIntentActivity(EducationManagementActivity.class);
            }
        });

        findViewById(R.id.ActionStartSubject).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Helper.StartIntentActivity(SubfieldSelectionActivity.class);
            }
        });

        MyButton btn = (MyButton) findViewById(R.id.ActionStartSubject);
        MessageHelper.Log("On main-activity");
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MessageHelper.Log("On main-activity button pressed");
                startActivity(new Intent(MainActivity.this, SubfieldSelectionActivity.class));
            }
        });

    }

}

package com.iust.staf.helper.UI.pages;

import android.os.Bundle;
import android.view.View;
import com.iust.staf.R;

public class SimplePage extends Page{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        findViewById(R.id.back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }
}

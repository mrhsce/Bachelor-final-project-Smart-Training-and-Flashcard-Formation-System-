package com.iust.staf.helper.UI.widgets;

import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;

import com.iust.staf.helper.simple.CustomFontHelper;

public class MyTextView extends AppCompatTextView {

    // **************************************** Constructors ***************************************

    public MyTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        CustomFontHelper.setCustomFont(this, context, attrs);
    }

    public MyTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        CustomFontHelper.setCustomFont(this, context, attrs);

    }

    // ******************************************** End ********************************************
}
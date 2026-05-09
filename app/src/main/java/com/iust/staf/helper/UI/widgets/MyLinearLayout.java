package com.iust.staf.helper.UI.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.iust.staf.helper.simple.LanguageHelper;

public class MyLinearLayout extends LinearLayout {

    // **************************************** Constructors ***************************************

    public MyLinearLayout(Context context) {
        super(context);
    }


    public MyLinearLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public MyLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);

    }

    // ****************************************** Override *****************************************

    @Override
    public View getChildAt(int index) {
        if (getOrientation() == HORIZONTAL) {
            if (!LanguageHelper.isRTL()) {
                return super.getChildAt(getChildCount() - index - 1);
            } else {
                return super.getChildAt(index);
            }
        } else {
            return super.getChildAt(index);
        }
    }

    // ******************************************** End ********************************************
}
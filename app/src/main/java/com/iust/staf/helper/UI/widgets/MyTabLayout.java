package com.iust.staf.helper.UI.widgets;

import android.content.Context;
import android.graphics.Typeface;
import android.support.annotation.NonNull;
import android.support.design.widget.TabLayout;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class 																																																																															MyTabLayout extends TabLayout {

    // ***************************************** Variables *****************************************

	private Typeface mTypeface;

	// **************************************** Constructors ***************************************

	public MyTabLayout(Context context) {
		super(context);
		mTypeface = null;
	}

	public MyTabLayout(Context context, AttributeSet attrs) {
		super(context, attrs);
		mTypeface = null;
	}

	public MyTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
		super(context, attrs, defStyleAttr);
		mTypeface = null;
	}

    // ***************************************** Initialize ****************************************

	public void initFonts(Typeface typeface) {
		mTypeface = typeface;
	}

	// ****************************************** Override *****************************************

	@Override
	public void addTab(@NonNull Tab tab) {
		if (mTypeface == null) {
			Log.d("Buggg", "you must first call initFonts on TabLayout to work");
		} else {
			super.addTab(tab);
			ViewGroup mainView = (ViewGroup) getChildAt(0);
			ViewGroup tabView = (ViewGroup) mainView.getChildAt(tab.getPosition());

			int tabChildCount = tabView.getChildCount();
			for (int i = 0; i < tabChildCount; i++) {
				View tabViewChild = tabView.getChildAt(i);
				if (tabViewChild instanceof TextView) {
					((TextView) tabViewChild).setTypeface(mTypeface, Typeface.BOLD);
				}
			}
		}


	}

	// ******************************************** End ********************************************

}
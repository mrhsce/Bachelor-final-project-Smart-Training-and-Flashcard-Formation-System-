package com.iust.staf.helper.UI;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.iust.staf.helper.UI.widgets.MyLinearLayout;
import com.iust.staf.helper.simple.Helper;
import com.iust.staf.helper.simple.LanguageHelper;

import java.util.ArrayList;

@SuppressWarnings("unused")
@SuppressLint("RtlHardcoded")
public class GUI {

    // **************************************** Const Variables ************************************

    public static final int TOP = Gravity.TOP;
    public static final int LEFT = Gravity.LEFT;
    public static final int RIGHT = Gravity.RIGHT;
    public static final int BOTTOM = Gravity.BOTTOM;
    public static final int CENTER = Gravity.CENTER;

    public static final int CENTER_TOP = Gravity.CENTER_HORIZONTAL | TOP;
    public static final int CENTER_LEFT = Gravity.CENTER_VERTICAL | LEFT;
    public static final int CENTER_RIGHT = Gravity.CENTER_VERTICAL | RIGHT;
    public static final int CENTER_BOTTOM = Gravity.CENTER_HORIZONTAL | BOTTOM;

    public static final int WRAP = ViewGroup.LayoutParams.WRAP_CONTENT;
    public static final int MATCH = ViewGroup.LayoutParams.MATCH_PARENT;

    // ****************************************** Variables ****************************************

    public static Typeface iranSharp = Typeface.DEFAULT;

    // **************************************** Initialize *****************************************

    public static void init() {
        AssetManager assetManager = Helper.getContext().getAssets();
        if (LanguageHelper.isRTL()) {
            iranSharp = Typeface.createFromAsset(assetManager, "fonts/iransharp/iransharp.ttf");
        }
    }

    // ****************************************** Scroll View **************************************

    public static void hideScrollBars(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    public static ScrollView createScrollView(int width, int height) {
        ScrollView view = new ScrollView(Helper.getContext());
        view.setLayoutParams(new FrameLayout.LayoutParams(width, height));
        return view;
    }

    public static HorizontalScrollView createHorizontalScrollView(int width, int height) {
        HorizontalScrollView view = new HorizontalScrollView(Helper.getContext());
        view.setLayoutParams(new FrameLayout.LayoutParams(width, height));
        return view;
    }

    // ***************************************************** direction *****************************

//    public static boolean isRtl(){
//
//        return directionality ==  Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC;
//    }

    // ***************************************************** Space *****************************************************

    public static View createLineSpace(int height) {
        return createLineSpace(height, 0);
    }

    public static View createLineSpace(int height, int color) {
        return createSpace(MATCH, height, color);
    }

    public static View createSpace(int size) {
        return createSpace(size, size, 0);
    }

    public static View createSpace(int width, int height) {
        return createSpace(width, height, 0);
    }

    public static View createSpace(int width, int height, int color) {
        LinearLayout view = createVLayout(width, height);
        view.setBackgroundColor(color);
        return view;
    }

    // ************************************************** LinearLayout *************************************************

    public static RelativeLayout createRelativeLayout(int width, int height) {
        RelativeLayout view = new RelativeLayout(Helper.getContext());
        view.setLayoutParams(new FrameLayout.LayoutParams(width, height));
        view.setGravity(Gravity.CENTER);
        view.setBackgroundColor(0);
        return view;
    }

    // ************************************************** LinearLayout *************************************************

    public static LinearLayout createVLayout(int width, int height) {
        return createVLayout(width, height, CENTER);
    }

    public static LinearLayout createHLayout(int width, int height) {
        return createHLayout(width, height, CENTER);
    }

    public static LinearLayout createVLayout(int width, int height, int gravity) {
        return createLayout(LinearLayout.VERTICAL, width, height, gravity);
    }

    public static LinearLayout createHLayout(int width, int height, int gravity) {
        return createLayout(LinearLayout.HORIZONTAL, width, height, gravity);
    }

    public static LinearLayout createLayout(int orientation, int width, int height, int gravity) {
        MyLinearLayout view = new MyLinearLayout(Helper.getContext());

        view.setOrientation(orientation);
        view.setLayoutParams(new FrameLayout.LayoutParams(width, height));
        view.setGravity(gravity);
        view.setBackgroundColor(0);

        return view;
    }

    // **************************************************** TextView ***************************************************

    public static TextView createTextView(int text, int width, int height,
                                          double size, Typeface typeface, int color, int gravity) {
        return createTextView(text, width, height, size, typeface, color, gravity);
    }

    public static TextView createTextView(String text, int width, int height,
                                          double size, Typeface typeface, int color, int gravity) {
        TextView view = new TextView(Helper.getContext());

        view.setText(text);
        view.setLayoutParams(new FrameLayout.LayoutParams(width, height));
        view.setTextSize((float) size * 1.1f);
        if (typeface != null)
            view.setTypeface(typeface);
        view.setTextColor(color);
        view.setGravity(gravity);
        view.setBackgroundColor(0);

        return view;
    }

    // ************************************************ Keyboard Helper ************************************************

    public static class KeyboardDetectorRelativeLayout extends RelativeLayout {

        // ******************************************** Variables ********************************************

        private ArrayList<KeyboardChanged> keyboardListener = new ArrayList<>();

        // ******************************************** Interfaces *******************************************

        public interface KeyboardChanged {
            void onShow();

            void onHide();
        }

        // ******************************************* Constructors ******************************************

        public KeyboardDetectorRelativeLayout(Context context) {
            super(context);
        }

        public KeyboardDetectorRelativeLayout(Context context, int layoutId) {
            super(context);
            setInflater(layoutId);
        }

        public void setInflater(int layoutId) {
            LayoutInflater inflater = (LayoutInflater)
                    getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            inflater.inflate(layoutId, this);
        }

        // ******************************** Keyboard Change Listener Functions *******************************

        private void notifyKeyboardShown() {
            for (KeyboardChanged listener : keyboardListener)
                listener.onShow();
        }

        private void notifyKeyboardHidden() {
            for (KeyboardChanged listener : keyboardListener)
                listener.onHide();
        }

        public void addKeyboardStateChangedListener(KeyboardChanged listener) {
            keyboardListener.add(listener);
        }

        public void removeKeyboardStateChangedListener(KeyboardChanged listener) {
            keyboardListener.remove(listener);
        }

        // ******************************************** Variables ********************************************

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            final int proposedHeight = MeasureSpec.getSize(heightMeasureSpec);
            final int actualHeight = getHeight();

            if (actualHeight > proposedHeight)
                notifyKeyboardShown();
            else if (actualHeight < proposedHeight)
                notifyKeyboardHidden();

            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }

        // *********************************************** End ***********************************************

    }

    // ****************************************************** End ******************************************************

}

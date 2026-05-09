package com.iust.staf.examination.model;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.iust.staf.R;

public class ExamPageUI {

    // ************************************* variables *********************************************

    LayoutInflater layoutInflater;
    Context context;
    View examDeclaration;
    View pageSorrounding;
    View examPageFront;
    View examPageBack;

    // ************************************ constructor ********************************************

    public ExamPageUI(Context context) {
        layoutInflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        pageSorrounding = layoutInflater.inflate(R.layout.exam_page_surrounding, null);
        examPageBack = layoutInflater.inflate(R.layout.exam_page_back, null);
        examPageFront = layoutInflater.inflate(R.layout.exam_page_front, null);
        examDeclaration = layoutInflater.inflate(R.layout.exam_declaration, null);
    }

    // ********************************* exam declaration xml **************************************

    public View getExamDeclaration() {
        return examDeclaration;
    }

    public TextView getExamDeclarationTextViewSubfield() {
        return (TextView) examDeclaration.findViewById(R.id.textViewSubfield);
    }

    public TextView getExamDeclarationTextViewDetails() {
        return (TextView) examDeclaration.findViewById(R.id.textViewDetails);
    }

    public Button getExamDeclarationButtonSkip() {
        return (Button) examDeclaration.findViewById(R.id.buttonSkip);
    }

    public Button getExamDeclarationButtonStart() {
        return (Button) examDeclaration.findViewById(R.id.buttonStart);
    }

    // ********************************* page surrounding xml **************************************

    public View getPageSorrounding() {
        return pageSorrounding;
    }

    public TextView getPageSorroundingTextViewCounter() {
        return (TextView) pageSorrounding.findViewById(R.id.questionCountTextView);
    }

    public TextView getPageSorroundingTextViewTitle() {
        return (TextView) pageSorrounding.findViewById(R.id.subfieldTitleTextView);
    }

    public Button getPageSorroundingButtonSkip() {
        return (Button) pageSorrounding.findViewById(R.id.buttonSkip);
    }

    public Button getPageSorroundingButtonReasponse1() {
        return (Button) pageSorrounding.findViewById(R.id.buttonResponse1);
    }

    public Button getPageSorroundingButtonReasponse2() {
        return (Button) pageSorrounding.findViewById(R.id.buttonResponse2);
    }

    public Button getPageSorroundingButtonReasponse3() {
        return (Button) pageSorrounding.findViewById(R.id.buttonResponse3);
    }

    public Button getPageSorroundingButtonReasponse4() {
        return (Button) pageSorrounding.findViewById(R.id.buttonResponse4);
    }

    public LinearLayout getPageSorroundingLayoutQuestionBody() {
        return (LinearLayout) pageSorrounding.findViewById(R.id.questionLayout);
    }

    // ********************************** exam page front xml **************************************

    public View getExamPageFront() {
        return examPageFront;
    }

    public TextView getExamPageFrontTextViewWordTitle() {
        return (TextView) examPageFront.findViewById(R.id.wordTitleTextView);
    }

    public ImageButton getExamPageFrontButtonTTS() {
        return (ImageButton) examPageFront.findViewById(R.id.ttsButton);
    }

    public Button getExamPageFrontButtonPageTurn() {
        return (Button) examPageFront.findViewById(R.id.pageTurnButton);
    }

    // *********************************** exam page back xml **************************************

    public View getExamPageBack() {
        return examPageBack;
    }

    public TextView getExamPageBackTextViewWordTitle() {
        return (TextView) examPageBack.findViewById(R.id.wordTitleTextView);
    }

    public TextView getExamPageBackTextViewEnglishDefinition() {
        return (TextView) examPageBack.findViewById(R.id.englishDefinitionTextView);
    }

    public ImageButton getExamPageBackButtonTTS() {
        return (ImageButton) examPageBack.findViewById(R.id.ttsButton);
    }

    public Button getExamPageBackButtonPageTurn() {
        return (Button) examPageBack.findViewById(R.id.pageTurnButton);
    }

    // ***************************************** end ***********************************************

}




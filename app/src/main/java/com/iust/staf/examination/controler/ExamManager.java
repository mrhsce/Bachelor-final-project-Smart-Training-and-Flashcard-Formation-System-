package com.iust.staf.examination.controler;


import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.iust.staf.examination.model.ExamPageUI;
import com.iust.staf.examination.view.ExaminatorActivity;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;
import com.iust.staf.helper.storage.database.models.testResult.TestResult;
import com.iust.staf.helper.storage.database.models.word.Word;
import com.iust.staf.main.view.TTSService;

import java.util.ArrayList;

public class ExamManager {

    // ************************************* constants *********************************************

    private final static Integer EXAM_QUESTION_COUNT = 10;

    // ************************************* variables *********************************************


    ExaminatorActivity parent;
    ExamPageUI examPageUI;
    LinearLayout main;

    TestResult currentTestResult;
    Subfield currentSubfield;
    ArrayList<Word> examWords;
    Integer currentWordIndex;


    // ************************************ constructor ********************************************

    public ExamManager(ExaminatorActivity parent, LinearLayout main) {
        this.main = main;
        this.parent = parent;
        examPageUI = new ExamPageUI(parent);
    }

    // *********************************** exam functions ******************************************

    public void examDeclaration(final String subfield) {
        main.removeAllViews();
        currentSubfield = DbQueryHelper.getSubfieldByName(subfield);
        examWords = DbQueryHelper.getRandomWordsFromSubfield(subfield, EXAM_QUESTION_COUNT);
        currentTestResult = new TestResult().initializeTestResults(examWords.size());
        currentWordIndex = 0;
        TextView subfieldTextView = examPageUI.getExamDeclarationTextViewSubfield();
        TextView detailsTextView = examPageUI.getExamDeclarationTextViewDetails();
        Button skipButton = examPageUI.getExamDeclarationButtonSkip();
        Button startButton = examPageUI.getExamDeclarationButtonStart();

        subfieldTextView.setText(DbQueryHelper.getRealNameOfSubfield(subfield));
        String state;
        switch (currentSubfield.getBaseSubfield().getState()) {
            case Subfield.SUBFIELD_NOT_STARTED:
                state = "is not started";
                break;
            case Subfield.SUBFIELD_BEING_STUDIED:
                state = "is being studied and proceeding will reset it";
                break;
            case Subfield.SUBFIELD_FINISHED:
                state = "has been finished and proceeding will reset it";
                break;
            default:
                state = "is not started";
                break;
        }
        detailsTextView.setText("You are going to take the test for " +
                DbQueryHelper.getRealNameOfSubfield(subfield) + " sub-field\n" + "This subfield " +
                state + "\n" + "the number of questions for this subfield is " + examWords.size() +
                "\n" + "press start to start the test or skip it to go to another sub-field");

        skipButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                examFinalizeUnsuccessfully(subfield);
            }
        });
        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                examInitialization(subfield);
            }
        });

        main.addView(examPageUI.getExamDeclaration());
    }

    private void examInitialization(final String subfield) {
        main.removeAllViews();
        main.addView(examPageUI.getPageSorrounding());

        examPageUI.getPageSorroundingTextViewCounter().setText("0/" + examWords.size());
        examPageUI.getPageSorroundingTextViewTitle().setText(DbQueryHelper.
                getParentNameOfSubfield(subfield) + DbQueryHelper.getRealNameOfSubfield(subfield));
        examPageUI.getPageSorroundingButtonSkip().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                examFinalizeUnsuccessfully(subfield);
            }
        });

        askQuestion(subfield);
    }

    private void askQuestion(final String subfield) {
        if (currentWordIndex >= examWords.size()) {
            examFinalizeSuccessfully(subfield);
        }
        else {
            examPageUI.getPageSorroundingLayoutQuestionBody().removeAllViews();
            examPageUI.getPageSorroundingLayoutQuestionBody().addView(examPageUI.getExamPageFront());

            // ********************************* page surrounding ******************************

            examPageUI.getPageSorroundingTextViewCounter().setText((currentWordIndex + 1) + "/" + examWords.size());

            examPageUI.getPageSorroundingButtonReasponse1().setEnabled(false);
            examPageUI.getPageSorroundingButtonReasponse1().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    currentTestResult.incrementResponseCount(1);
                    currentWordIndex++;
                    askQuestion(subfield);
                }
            });

            examPageUI.getPageSorroundingButtonReasponse2().setEnabled(false);
            examPageUI.getPageSorroundingButtonReasponse2().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    currentTestResult.incrementResponseCount(2);
                    currentWordIndex++;
                    askQuestion(subfield);
                }
            });

            examPageUI.getPageSorroundingButtonReasponse3().setEnabled(false);
            examPageUI.getPageSorroundingButtonReasponse3().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    currentTestResult.incrementResponseCount(3);
                    currentWordIndex++;
                    askQuestion(subfield);
                }
            });

            examPageUI.getPageSorroundingButtonReasponse4().setEnabled(false);
            examPageUI.getPageSorroundingButtonReasponse4().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    currentTestResult.incrementResponseCount(4);
                    currentWordIndex++;
                    askQuestion(subfield);
                }
            });

            // ********************************* page front ***************************

            examPageUI.getExamPageFrontTextViewWordTitle().setText(examWords.get(currentWordIndex).
                    getBaseWord().getTitle());
            examPageUI.getExamPageFrontButtonTTS().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TTSService.Speak(parent, examWords.get(currentWordIndex).
                            getBaseWord().getTitle());
                }
            });
            examPageUI.getExamPageFrontButtonPageTurn().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    examPageUI.getPageSorroundingLayoutQuestionBody().removeAllViews();
                    examPageUI.getPageSorroundingLayoutQuestionBody().addView(examPageUI.getExamPageBack());

                    examPageUI.getPageSorroundingButtonReasponse1().setEnabled(true);
                    examPageUI.getPageSorroundingButtonReasponse2().setEnabled(true);
                    examPageUI.getPageSorroundingButtonReasponse3().setEnabled(true);
                    examPageUI.getPageSorroundingButtonReasponse4().setEnabled(true);
                }
            });

            // ********************************* page back ******************************

            examPageUI.getExamPageBackTextViewWordTitle().setText(examWords.get(currentWordIndex).
                    getBaseWord().getTitle());
            examPageUI.getExamPageBackTextViewEnglishDefinition().setText(examWords.get(currentWordIndex).
                    getBaseWord().getEnglishDescription());
            examPageUI.getExamPageBackButtonTTS().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TTSService.Speak(parent, examWords.get(currentWordIndex).
                            getBaseWord().getTitle());
                }
            });
            examPageUI.getExamPageBackButtonPageTurn().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    examPageUI.getPageSorroundingLayoutQuestionBody().removeAllViews();
                    examPageUI.getPageSorroundingLayoutQuestionBody().addView(examPageUI.getExamPageFront());
                }
            });

            // ********************************* end ask question ******************************
        }
    }

    private void examFinalizeSuccessfully(String subfield) {
        parent.recieveExamResults(currentTestResult.finalizeTestResult());
    }

    private void examFinalizeUnsuccessfully(String subfield) {
        parent.recieveExamResults(null);
    }

    // ***************************************** end ***********************************************

}

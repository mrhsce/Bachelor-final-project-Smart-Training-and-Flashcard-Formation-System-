package com.iust.staf.helper.storage.database.models.testResult;


import java.util.Date;

import io.realm.RealmObject;

public class RealmTestResult extends RealmObject {

    // ***************************************** Variables *****************************************

    private Date date;
    private int result;  //It is percent
    private int questionCount;
    private int answersCount1;
    private int answersCount2;
    private int answersCount3;
    private int answersCount4;

    // **************************************** Constructors ***************************************

    public RealmTestResult() {

    }

    public RealmTestResult(Date date, int result, int questionCount, int answersCount1,
                           int answersCount2, int answersCount3, int answersCount4) {
        this.date = date;
        this.result = result;
        this.questionCount = questionCount;
        this.answersCount1 = answersCount1;
        this.answersCount2 = answersCount2;
        this.answersCount3 = answersCount3;
        this.answersCount4 = answersCount4;
    }

    // ****************************************** Getters ******************************************

    public Date getDate() {
        return date;
    }

    public int getResult() {
        return result;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public int getAnswersCount1() {
        return answersCount1;
    }

    public int getAnswersCount2() {
        return answersCount2;
    }

    public int getAnswersCount3() {
        return answersCount3;
    }

    public int getAnswersCount4() {
        return answersCount4;
    }

    // ****************************************** Setters ******************************************

    public void setDate(Date date) {
        this.date = date;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setQuestionCount(int questionCount) {
        this.questionCount = questionCount;
    }

    public void setAnswersCount1(int answersCount1) {
        this.answersCount1 = answersCount1;
    }

    public void setAnswersCount2(int answersCount2) {
        this.answersCount2 = answersCount2;
    }

    public void setAnswersCount3(int answersCount3) {
        this.answersCount3 = answersCount3;
    }

    public void setAnswersCount4(int answersCount4) {
        this.answersCount4 = answersCount4;
    }

    // ******************************************** End ********************************************

}

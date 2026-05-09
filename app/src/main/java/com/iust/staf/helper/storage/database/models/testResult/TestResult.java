package com.iust.staf.helper.storage.database.models.testResult;

import com.iust.staf.helper.storage.database.controler.DbManipulationHelper;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TestResult {

    // ***************************************** Variables *****************************************

    private RealmTestResult realmTestResult;

    // **************************************** Constructors ***************************************

    public TestResult() {
        this.realmTestResult = new RealmTestResult();
    }

    public TestResult(RealmTestResult realmTestResult) {
        this.realmTestResult = realmTestResult;
    }

    public TestResult(Date date, int result, int questionCount, int answersCount1,
                      int answersCount2, int answersCount3, int answersCount4) {
        this.realmTestResult = new RealmTestResult(date, result, questionCount, answersCount1, answersCount2,
                answersCount3, answersCount4);
    }

    public TestResult(int result, int questionCount, int answersCount1,
                      int answersCount2, int answersCount3, int answersCount4) {
        this.realmTestResult = new RealmTestResult(new Date(), result, questionCount, answersCount1, answersCount2,
                answersCount3, answersCount4);
    }

    // ****************************************** Helper *******************************************

    public void incrementResponseCount(Integer responseCode) {
        switch (responseCode) {
            case 1:
                realmTestResult.setAnswersCount1(realmTestResult.getAnswersCount1() + 1);
                break;
            case 2:
                realmTestResult.setAnswersCount2(realmTestResult.getAnswersCount2() + 1);
                break;
            case 3:
                realmTestResult.setAnswersCount3(realmTestResult.getAnswersCount3() + 1);
                break;
            case 4:
                realmTestResult.setAnswersCount4(realmTestResult.getAnswersCount4() + 1);
                break;
        }
    }

    public TestResult initializeTestResults(Integer questionCount) {
        realmTestResult.setQuestionCount(questionCount);
        realmTestResult.setAnswersCount1(0);
        realmTestResult.setAnswersCount2(0);
        realmTestResult.setAnswersCount3(0);
        realmTestResult.setAnswersCount4(0);
        return this;
    }

    public TestResult finalizeTestResult() {
        realmTestResult.setDate(new Date());
        float result = (realmTestResult.getAnswersCount2() +
                realmTestResult.getAnswersCount3() * 2 +
                realmTestResult.getAnswersCount4() * 3) /
                (float) (realmTestResult.getQuestionCount() * 3);
        result *= 100;
        realmTestResult.setResult((int) (result));
        return this;
    }

    public String getFormatedTime(){
        return new SimpleDateFormat("dd/MM/yyyy").format(realmTestResult.getDate()).toString();
    }

    public void saveToDb() {
        DbManipulationHelper.addResult(this);
    }

    // ****************************************** Getters ******************************************

    public RealmTestResult getBaseTestResult() {
        return realmTestResult;
    }

    // ******************************************** End ********************************************

}

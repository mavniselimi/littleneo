package com.hupt.littleneo.model;

public class Question {

    private int qid;
    private String sid;
    private String questionText;
    private String subCoding;
    private String upCoding;
    private int subRelatedQuestionNumber;
    private String subparameter;
    private String canditateNo;
    private String upparameter;

    public Question() {}

    public int getQid() { return qid; }
    public void setQid(int qid) { this.qid = qid; }

    public String getSid() { return sid; }
    public void setSid(String sid) { this.sid = sid; }

    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }

    public String getSubCoding() { return subCoding; }
    public void setSubCoding(String subCoding) { this.subCoding = subCoding; }

    public String getUpCoding() { return upCoding; }
    public void setUpCoding(String upCoding) { this.upCoding = upCoding; }

    public int getSubRelatedQuestionNumber() { return subRelatedQuestionNumber; }
    public void setSubRelatedQuestionNumber(int subRelatedQuestionNumber) { this.subRelatedQuestionNumber = subRelatedQuestionNumber; }

    public String getSubparameter() { return subparameter; }
    public void setSubparameter(String subparameter) { this.subparameter = subparameter; }

    public String getCanditateNo() { return canditateNo; }
    public void setCanditateNo(String canditateNo) { this.canditateNo = canditateNo; }

    public String getUpparameter() { return upparameter; }
    public void setUpparameter(String upparameter) { this.upparameter = upparameter; }
    public boolean isReverseScored() { return "T".equalsIgnoreCase(canditateNo);}
}
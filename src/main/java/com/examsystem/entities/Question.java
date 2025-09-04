package com.examsystem.entities;


public class Question {

	private String questionId;
    private String examId;
    private String questionText;
    private String questionType;   
    private Integer marks;

    // For MCQ
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctOption;

    // For Coding
    private String inputFormat;
    private String outputFormat;
    private String sampleInput;
    private String sampleOutput;
    private String hiddenTestCases;
    public void setQuestionId(String questionId) {
		this.questionId = questionId;
	}
	public void setExamId(String examId) {
		this.examId = examId;
	}
	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}
	public void setQuestionType(String questionType) {
		this.questionType = questionType;
	}
	public void setMarks(Integer marks) {
		this.marks = marks;
	}
	public void setOptionA(String optionA) {
		this.optionA = optionA;
	}
	public void setOptionB(String optionB) {
		this.optionB = optionB;
	}
	public void setOptionC(String optionC) {
		this.optionC = optionC;
	}
	public void setOptionD(String optionD) {
		this.optionD = optionD;
	}
	public void setCorrectOption(String correctOption) {
		this.correctOption = correctOption;
	}
	public void setInputFormat(String inputFormat) {
		this.inputFormat = inputFormat;
	}
	public void setOutputFormat(String outputFormat) {
		this.outputFormat = outputFormat;
	}
	public void setSampleInput(String sampleInput) {
		this.sampleInput = sampleInput;
	}
	public void setSampleOutput(String sampleOutput) {
		this.sampleOutput = sampleOutput;
	}
	public void setHiddenTestCases(String hiddenTestCases) {
		this.hiddenTestCases = hiddenTestCases;
	}
    
}

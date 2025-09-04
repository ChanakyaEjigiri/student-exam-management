package com.examsystem.entities;

public class Answers {
	
	private String answerId;          // PK
    private String studentExamId;     // FK → StudentExam.studentExamId
    private String questionId;        // FK → Question.questionId

    // For MCQ
    private String selectedOption;    // A / B / C / D
    private Boolean isCorrect;

    // For Coding / Descriptive
    private String codeSubmitted;  
    private String language;       
    private String executionResult; 

    public String getAnswerId() {
		return answerId;
	}
	public void setAnswerId(String answerId) {
		this.answerId = answerId;
	}
	public String getStudentExamId() {
		return studentExamId;
	}
	public void setStudentExamId(String studentExamId) {
		this.studentExamId = studentExamId;
	}
	public String getQuestionId() {
		return questionId;
	}
	public void setQuestionId(String questionId) {
		this.questionId = questionId;
	}
	public String getSelectedOption() {
		return selectedOption;
	}
	public void setSelectedOption(String selectedOption) {
		this.selectedOption = selectedOption;
	}
	public Boolean getIsCorrect() {
		return isCorrect;
	}
	public void setIsCorrect(Boolean isCorrect) {
		this.isCorrect = isCorrect;
	}
	public String getCodeSubmitted() {
		return codeSubmitted;
	}
	public void setCodeSubmitted(String codeSubmitted) {
		this.codeSubmitted = codeSubmitted;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getExecutionResult() {
		return executionResult;
	}
	public void setExecutionResult(String executionResult) {
		this.executionResult = executionResult;
	}


}

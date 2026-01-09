package calculator.Constant;

public enum OutputMessage {
    QUESTION_COMMENT("덧셈할 문자열을 입력해 주세요."),
    RESULT_COMMENT("결과 : ");

    private final String message;

    OutputMessage(String message){
        this.message=message;
    }

    public String getMessage(){
        return this.message;
    }
}

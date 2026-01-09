package calculator.Constant;

public enum ErrorMessage {
    INPUT_NULL("입력값이 빈 문자열입니다."),
    INPUT_CUSTOM_DELIMITER_FORMAT_ERROR("입력값의 커스텀 구분자 형식이 잘못됐습니다."),
    INPUT_CUSTOM_DELIMITER_NULL("입력값의 커스텀 구분자가 빈 문자열입니다."),
    INPUT_BODY_NULL("입력값의 몸통이 빈 문자열입니다.");

    private final String message;

    ErrorMessage(String message){
        this.message=message;
    }

    public String getMessage(){
        return this.message;
    }
}

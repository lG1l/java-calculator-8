package calculator.Constant;

public enum ErrorMessage {
    INPUT_NULL("입력값이 빈 문자열입니다.");

    private final String message;

    ErrorMessage(String message){
        this.message=message;
    }

    public String getMessage(){
        return this.message;
    }
}

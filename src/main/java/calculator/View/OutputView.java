package calculator.View;

import calculator.Constant.OutputMessage;

public class OutputView {
    public static void printSum(int sum) {
        System.out.println(OutputMessage.RESULT_COMMENT.getMessage() + sum);
    }
}

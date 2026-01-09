package calculator.View;

import calculator.Constant.ErrorMessage;
import calculator.Constant.OutputMessage;
import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static String askString() {
        System.out.println(OutputMessage.QUESTION_COMMENT.getMessage());

        String input = Console.readLine();
        validateInput(input);

        return input;
    }

    private static void validateInput(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_NULL.getMessage());
        }
    }
}
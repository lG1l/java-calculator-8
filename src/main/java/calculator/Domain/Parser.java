package calculator.Domain;

import calculator.Constant.ErrorMessage;

public class Parser {
    private String delimiter = "[,:]";
    private String body;

    public Parser(String input) {
        int startIndex = 0;
        if (input.startsWith("//")) {
            startIndex = plusCustomDelimiter(input);
        }

        validateBody(startIndex, input.length() - 1);
        this.body = input.substring(startIndex);
    }

    private int plusCustomDelimiter(String input) {
        int endIndex = input.indexOf("\\n");
        validateDelimiter(endIndex, input);
        this.delimiter = this.delimiter.concat("|\\Q" + input.substring(2, endIndex) + "\\E");
        return endIndex + 2;
    }

    private void validateDelimiter(int endIndex, String input) {
        if (endIndex == -1) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_CUSTOM_DELIMITER_FORMAT_ERROR.getMessage());
        }
        if (endIndex == 2) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_CUSTOM_DELIMITER_NULL.getMessage());
        }
    }

    private void validateBody(int startIndex, int endIndex) {
        if (startIndex > endIndex) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_BODY_NULL.getMessage());
        }
    }
}

package calculator;

import static java.beans.Beans.isInstanceOf;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.Constant.ErrorMessage;
import calculator.Domain.Parser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ParserTest {
    @Test
    @DisplayName("커스텀 구분자 끝나는 기호가 없을때 예외처리")
    void customDelimiterEndFormatErrorTest() {
        assertThatThrownBy(() -> new Parser("//'2'4'5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INPUT_CUSTOM_DELIMITER_FORMAT_ERROR.getMessage());
    }

    @Test
    @DisplayName("커스텀 구분자가 빈 문자열일때 예외처리")
    void customDelimiterNullTest() {
        assertThatThrownBy(() -> new Parser("//\\n,2:4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INPUT_CUSTOM_DELIMITER_NULL.getMessage());
    }

    @Test
    @DisplayName("커스텀 구분자를 제외한 몸통이 빈 문자열일때 예외처리")
    void inputBodyNullTest() {
        assertThatThrownBy(() -> new Parser("//'\\n"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INPUT_BODY_NULL.getMessage());
    }
}

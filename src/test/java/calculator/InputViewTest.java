package calculator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.Constant.ErrorMessage;
import calculator.View.InputView;
import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class InputViewTest {
    @AfterEach
    void closeConsole() {
        Console.close();
    }

    @Test
    @DisplayName("빈문자열 입력 예외처리 테스트")
    void inputNullTest() {
        String input = "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        assertThatThrownBy(() -> InputView.askString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INPUT_NULL.getMessage());
    }
}

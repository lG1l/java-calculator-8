package calculator.Domain;

import java.util.List;

public class Calculator {
    private final List<Integer> numbers;

    public Calculator(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public int calcurate() {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}

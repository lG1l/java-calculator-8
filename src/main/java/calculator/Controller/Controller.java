package calculator.Controller;

import calculator.Domain.Calculator;
import calculator.Domain.Parser;
import calculator.View.InputView;
import calculator.View.OutputView;

public class Controller {
    public void run() {
        Parser parser = new Parser(InputView.askString());
        Calculator calculator = new Calculator(parser.getNumbers());
        OutputView.printSum(calculator.calcurate());
    }
}

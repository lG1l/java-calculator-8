package calculator;

public class RunCalculator {
    public void run() {
        IOConsole console = new IOConsole();
        InputDTO input = new InputDTO(console.readInput());

        StringParser parser = new StringParser();
        StringsDTO strings = parser.parse(input);
    }
}

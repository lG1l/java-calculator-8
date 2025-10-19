package calculator;

import java.util.regex.Pattern;

public class StringParser {
    public StringsDTO parse(InputDTO input) {
        String delimiter = ",|:";
        String rawString = input.getInput();

        while (containsCustomDelimiter(rawString)) {
            int delimiterLength = delimiter.length();

            delimiter = getCombineDelimiter(rawString, delimiter);

            int newDelimiterLength = delimiter.length() - delimiterLength;
            rawString = setRawString(rawString, newDelimiterLength);
        }

        return new StringsDTO(rawString.split(delimiter));
    }

    private boolean containsCustomDelimiter(String rawString) {
        int endIndex = rawString.indexOf("\\n");

        if (rawString.startsWith("//") && (endIndex != -1)) {
            return true;
        }
        return false;
    }

    private String getCombineDelimiter(String rawString, String delimiter) {
        int endIndex = rawString.indexOf("\\n");

        String plusDelimiter = rawString.substring(2, endIndex);
        plusDelimiter = "|" + Pattern.quote(plusDelimiter);
        delimiter = delimiter.concat(plusDelimiter);

        return delimiter;
    }

    private String setRawString(String rawString, int startIndex) {
        int endIndex = rawString.length();
        return rawString.substring(startIndex, endIndex);
    }
}

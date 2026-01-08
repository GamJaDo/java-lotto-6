package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class WinningNumbers {

    private List<Integer> numbers;

    public WinningNumbers(String winningNumbers) {
        String[] splitNumbers = winningNumbers.split(",");
        validateCommaSeparated(splitNumbers);
        this.numbers = parseAndValidateNumbers(splitNumbers);
    }

    private void validateCommaSeparated(String[] splitNumbers) {
        if (splitNumbers.length < 2) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 콤마(,)로 구분되어야 합니다.");
        }
    }

    private List<Integer> parseAndValidateNumbers(String[] splitNumbers) {
        List<Integer> numbers = new ArrayList<>();
        for (String number : splitNumbers) {
            if (!number.matches("\\d+")) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자로 입력되야 합니다.");
            }
            numbers.add(Integer.parseInt(number));
        }
        return numbers;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}

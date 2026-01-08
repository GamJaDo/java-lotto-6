package lotto.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {

    private final List<Integer> numbers;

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
            validateNumber(number);
            validateSize(Integer.parseInt(number));
            numbers.add(Integer.parseInt(number));
        }
        validateCount(numbers);
        validateDuplication(numbers);
        return numbers;
    }

    private void validateNumber(String number) {
        if (!number.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자로 입력되야 합니다.");
        }
    }

    private void validateSize(int number) {
        if (number < 1 || number >45) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 사이의 숫자로 입력해야 합니다.");
        }
    }

    private void validateCount(List<Integer> numbers) {
        if (!(numbers.size() == 6)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6자리를 입력해야 합니다.");
        }
    }

    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> setNumbers = new HashSet<>(numbers);
        if (numbers.size() != setNumbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복된 숫자를 넣을 수 없습니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}

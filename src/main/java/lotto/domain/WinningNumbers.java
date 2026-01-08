package lotto.domain;

import java.util.List;

public class WinningNumbers {

    private List<Integer> numbers;

    public WinningNumbers(String winningNumbers) {
        validateCommaSeparatedNumbers(winningNumbers);
    }

    private void validateCommaSeparatedNumbers(String winningNumbers) {
        String[] splitNumbers = winningNumbers.split(",");

        if (splitNumbers.length < 2) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 콤마(,)로 구분되어야 합니다.");
        }

        for (String number : splitNumbers) {
            if (!number.matches("\\d+")) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자만 입력해야 합니다.");
            }
        }
    }
}

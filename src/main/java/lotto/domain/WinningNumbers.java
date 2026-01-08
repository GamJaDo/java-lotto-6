package lotto.domain;

import java.util.List;

public class WinningNumbers {

    private List<Integer> numbers;

    public WinningNumbers(String winningNumbers) {
        validateHasComma(winningNumbers);
    }

    private void validateHasComma(String winningNumbers) {
        if (!winningNumbers.contains(",")) {
            throw new IllegalArgumentException("[ERROR] 구분자 콤마(,)가 존재하지 않습니다.");
        }
    }
}

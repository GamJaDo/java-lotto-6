package lotto.domain;

import java.util.List;

public class BonusNumber {

    private final int number;

    public BonusNumber(String number, WinningNumbers winningNumbers) {
        validateNumber(number);
        validateSize(Integer.parseInt(number));
        validateDuplication(Integer.parseInt(number), winningNumbers.getNumbers());
        this.number = Integer.parseInt(number);
    }

    private void validateNumber(String number) {
        if (!number.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자로 입력해야 합니다.");
        }
    }

    private void validateSize(int number) {
        if (1 > number || 45 < number) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 사이의 숫자로 입력해야 합니다.");
        }
    }

    private void validateDuplication(int number, List<Integer> winningNumbers) {
        for (int i=0; i<winningNumbers.size(); i++) {
            if (winningNumbers.get(i) == number) {
                throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호중에 중복된 숫자가 없어야 합니다.");
            }
        }
        /*
        if (winningNumbers.contains(number)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호중에 중복된 숫자가 없어야 합니다.");
        } -> 이런 방법도 고려
         */
    }

    public int getNumber() {
        return number;
    }
}

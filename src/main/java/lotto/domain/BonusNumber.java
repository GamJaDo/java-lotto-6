package lotto.domain;

public class BonusNumber {

    private int number;

    public BonusNumber(String number) {
        validateNumber(number);
    }

    private void validateNumber(String number) {
        if (!number.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자로 입력해야 합니다.");
        }
    }
}

package lotto.domain;

public class BonusNumber {

    private final int number;

    public BonusNumber(String number) {
        validateNumber(number);
        validateSize(Integer.parseInt(number));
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

    public int getNumber() {
        return number;
    }
}

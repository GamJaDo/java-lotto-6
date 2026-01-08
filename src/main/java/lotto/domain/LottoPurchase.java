package lotto.domain;

public class LottoPurchase {

    private int amount;

    public LottoPurchase(String amount) {
        validateDigit(amount);
        this.amount = Integer.parseInt(amount);
    }

    private void validateDigit(String amount) {
        if (!amount.matches("\\+d")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자로 입력해야 합니다.");
        }
    }


}

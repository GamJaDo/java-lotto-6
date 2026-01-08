package lotto.domain;

public class LottoPurchase {

    private int amount;

    public LottoPurchase(String amount) {
        validateDigit(amount);
        validateDivisibility(Integer.parseInt(amount));
        this.amount = Integer.parseInt(amount);
    }

    private void validateDigit(String amount) {
        if (!amount.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자로 입력해야 합니다.");
        }
    }

    private void validateDivisibility(int amount) {
        if (!(amount % 1000 == 0)) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위로 입력해야 합니다.");
        }
    }

    public int getAmount() {
        return amount;
    }

    public int getLottoCount() {
        return this.amount / 1000;
    }
}

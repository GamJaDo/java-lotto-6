package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.LottoPurchase;

public class InputView {

    public LottoPurchase readLottoPurchase() {
        System.out.println("구입금액을 입력해 주세요.");
        String lottoPurchase = Console.readLine();
        return new LottoPurchase(lottoPurchase);
    }
}

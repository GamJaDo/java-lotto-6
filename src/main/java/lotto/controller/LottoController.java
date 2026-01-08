package lotto.controller;

import lotto.domain.LottoPurchase;
import lotto.view.InputView;

public class LottoController {

    private final InputView inputView = new InputView();

    public void run() {
        LottoPurchase lottoPurchase = readLottoPurchaseTyr();
    }

    private LottoPurchase readLottoPurchaseTyr() {
        while (true) {
            try {
                return inputView.readLottoPurchase();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoPurchase;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        LottoPurchase lottoPurchase = readLottoPurchaseTyr();
        List<Lotto> lottos = readLottosTry(lottoPurchase);

        outputView.printLottos(lottos);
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

    private List<Lotto> readLottosTry(LottoPurchase lottoPurchase) {
        while (true) {
            try {
                return inputView.readLottos(lottoPurchase);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

package lotto.controller;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoPurchase;
import lotto.domain.WinningNumbers;
import lotto.domain.WinningStatistics;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        LottoPurchase lottoPurchase = readLottoPurchaseTyr();
        List<Lotto> lottos = readLottosTry(lottoPurchase);

        outputView.printLottos(lottos);

        WinningNumbers winningNumbers = readWinningNumbersTry();
        BonusNumber bonusNumber = readBonusNumberTry(winningNumbers);

        WinningStatistics winningStatistics = outputView.printWinningStatistics(lottos, winningNumbers,
            bonusNumber);
        outputView.printRateOfReturn(lottoPurchase, winningStatistics);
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

    private WinningNumbers readWinningNumbersTry() {
        while (true) {
            try {
                return inputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private BonusNumber readBonusNumberTry(WinningNumbers winningNumbers) {
        while (true) {
            try {
                return inputView.readBonusNumber(winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

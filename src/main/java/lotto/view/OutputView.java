package lotto.view;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoPurchase;
import lotto.domain.RateOfReturn;
import lotto.domain.WinningNumbers;
import lotto.domain.WinningStatistics;
import lotto.domain.WinningOutline;

public class OutputView {

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            lotto.printLottoNumbers();
        }
    }

    public WinningStatistics printWinningStatistics(List<Lotto> lottos, WinningNumbers winningNumbers,
        BonusNumber bonusNumber) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        WinningStatistics winningStatistics = new WinningStatistics();
        winningStatistics.calculateStatistics(lottos, winningNumbers, bonusNumber);
        WinningOutline.printWinningStatus(winningStatistics);
        return winningStatistics;
    }

    public void printRateOfReturn(LottoPurchase lottoPurchase, WinningStatistics winningStatistics) {
        RateOfReturn rateOfReturn = new RateOfReturn();
        rateOfReturn.calculateRateOfReturn(lottoPurchase, winningStatistics);
        System.out.println("총 수익률은 " + String.format("%.2f", rateOfReturn.getRateOfReturn()) + "%입니다.");
    }
}

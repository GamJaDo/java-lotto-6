package lotto.view;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.WinningNumbers;
import lotto.domain.WinningStatistics;
import lotto.domain.WinningPrint;

public class OutputView {

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            lotto.printLottoNumbers();
        }
    }

    public void printWinningStatistics(List<Lotto> lottos, WinningNumbers winningNumbers,
        BonusNumber bonusNumber) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        WinningStatistics winningStatistics = new WinningStatistics();
        winningStatistics.calculateStatistics(lottos, winningNumbers, bonusNumber);
        WinningPrint.printWinningStatus(winningStatistics);
    }
}

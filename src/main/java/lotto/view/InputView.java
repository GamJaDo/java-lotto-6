package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoPurchase;
import lotto.domain.WinningNumbers;

public class InputView {

    public LottoPurchase readLottoPurchase() {
        System.out.println("구입금액을 입력해 주세요.");
        String lottoPurchase = Console.readLine();
        return new LottoPurchase(lottoPurchase);
    }

    public List<Lotto> readLottos(LottoPurchase lottoPurchase) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i=0; i<lottoPurchase.getLottoCount(); i++) {
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return lottos;
    }

    public WinningNumbers readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String winningNumbers = Console.readLine();
        return new WinningNumbers(winningNumbers);
    }

    public BonusNumber readBonusNumber(WinningNumbers winningNumbers) {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String bonusNumber = Console.readLine();
        return new BonusNumber(bonusNumber, winningNumbers);
    }
}

package lotto.view;

import java.util.List;
import lotto.domain.Lotto;

public class OutputView {

    public void printLottos(List<Lotto> lottos) {
        for (int i=0; i<lottos.size(); i++) {
            lottos.get(i).printLottoNumbers();
        }
    }
}

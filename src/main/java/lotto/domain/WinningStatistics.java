package lotto.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WinningStatistics {

    private final List<Integer> statistics;

    public WinningStatistics() {
        this.statistics = new ArrayList<>(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0));
    }

    public void calculateStatistics(List<Lotto> lottos, WinningNumbers winningNumbers,
        BonusNumber bonusNumber) {
        for (Lotto lotto : lottos) {
            int matchCount = numberMatchCount(lotto.getNumbers(), winningNumbers.getNumbers());
            if (matchCount == 6) {
                statistics.set(0, +1);
                continue;
            }
            if (matchCount == 5 && isSecond(lotto.getNumbers(), bonusNumber.getNumber())) {
                statistics.set(1, +1);
                continue;
            }
            statistics.set(6-(matchCount-1), +1);
        }
    }

    private int numberMatchCount(List<Integer> lottoNumbers, List<Integer> winningNumbers) {
        int matchCount = 0;
        for (int i = 0; i < lottoNumbers.size(); i++) {
            if (isMatching(lottoNumbers.get(i), winningNumbers)) {
                matchCount += 1;
            }
        }
        return matchCount;
    }

    private boolean isMatching(int number, List<Integer> winningNumbers) {
        for (int j = 0; j < winningNumbers.size(); j++) {
            if (number == winningNumbers.get(j)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSecond(List<Integer> lottoNumbers, int bonusNumber) {
        for (int i=0; i<lottoNumbers.size(); i++) {
            if (lottoNumbers.get(i) == bonusNumber) {
                return true;
            }
        }
        return false;
    }

    public List<Integer> getStatistics() {
        return statistics;
    }
}

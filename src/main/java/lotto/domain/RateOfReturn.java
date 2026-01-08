package lotto.domain;

import java.util.List;

public class RateOfReturn {

    private double rateOfReturn;

    public RateOfReturn() {
        this.rateOfReturn = 0;
    }

    public void calculateRateOfReturn(LottoPurchase lottoPurchase, WinningStatistics winningStatistics) {
        this.rateOfReturn = WinningOutline.calculateRateOfReturn(lottoPurchase, winningStatistics);
    }

    public double getRateOfReturn() {
        return rateOfReturn;
    }
}

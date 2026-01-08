package lotto.domain;

import java.util.List;

public enum WinningOutline {

    FIRST("6개 일치", 2000000000),
    SECOND("5개 일치, 보너스 볼 일치", 30000000),
    THIRD("5개 일치", 1500000),
    FOURTH("4개 일치", 50000),
    FIFTH("3개 일치", 5000);

    private String comment;
    private int prizeMoney;

    private WinningOutline(String comment, int prizeMoney) {
        this.comment = comment;
        this.prizeMoney = prizeMoney;
    }

    public static void printWinningStatus(WinningStatistics winningStatistics) {
        List<WinningOutline> winningOutlines = List.of(WinningOutline.FIRST, WinningOutline.SECOND,
            WinningOutline.THIRD, WinningOutline.FOURTH, WinningOutline.FIFTH);
        List<Integer> statistics = winningStatistics.getStatistics();

        for (int i = statistics.size() - 4; i > -1; i--) {
            System.out.println(winningOutlines.get(i).comment + " (" + String.format("%,d",
                winningOutlines.get(i).prizeMoney) + "원) - "
                + statistics.get(i) + "개");
        }
    }

    public static double calculateRateOfReturn(LottoPurchase lottoPurchase,
        WinningStatistics winningStatistics) {
        List<WinningOutline> winningOutlines = List.of(WinningOutline.FIRST, WinningOutline.SECOND,
            WinningOutline.THIRD, WinningOutline.FOURTH, WinningOutline.FIFTH);
        List<Integer> statistics = winningStatistics.getStatistics();

        double lottoPrizeMoneySum = 0;
        for (int i = statistics.size() - 4; i > -1; i--) {
            lottoPrizeMoneySum += winningOutlines.get(i).prizeMoney * statistics.get(i);
        }

        return lottoPrizeMoneySum / lottoPurchase.getAmount() * 100;
    }
}

package view;

import java.util.List;
import java.util.Map;
import model.Lotto;
import model.Ranking;

public class OutputView {

    public static void printlnLottoNum(List<Lotto> lottoList) {
        System.out.println(lottoList.size() + "개를 구매했습니다.");
        for(Lotto lists : lottoList) {
            System.out.println(lists.getNumbers());
        }
    }

    public static void printResult(double earningRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", earningRate);
    }

    public static void printlnStatics(Map<Ranking, Integer> statistics) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Ranking rank : Ranking.values()) {
            if (rank == Ranking.NONE) continue;
            System.out.printf(
                    "%s (%s원) - %d개%n",
                    rank.getMessage(),
                    String.format("%,d", rank.getReward()),
                    statistics.getOrDefault(rank, 0)
            );
        }
    }


}

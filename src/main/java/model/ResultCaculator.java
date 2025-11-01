package model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ResultCaculator {


    public static double earningRate(List<Lotto> lottolist, WinningLotto winningLotto) {
        int totalReward = 0;
        for (Lotto lotto : lottolist) {
            Ranking rank = winningLotto.compareLoto(lotto);
            totalReward += rank.getReward();
        }
        return (double) totalReward / (LottoMachine.LOTTO_PRICE * lottolist.size()) * 100;

    }

    public static Map<Ranking, Integer> statisticalCalculation
            (List<Lotto> lottos, WinningLotto winningLotto){
        Map<Ranking, Integer> result = new EnumMap<>(Ranking.class);
        for(Lotto lotto : lottos) {
            Ranking rank = winningLotto.compareLoto(lotto);
            result.put(rank, result.getOrDefault(rank,0) + 1);

        }
        return result;
    }


}
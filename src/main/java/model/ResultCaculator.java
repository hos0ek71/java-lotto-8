package model;

import java.util.List;

public class ResultCaculator {

    public static int earningRate(List<Lotto> lottolist, WinningLotto winningLotto) {
        int totalReward = 0;
        for (Lotto lotto : lottolist) {
            Ranking rank = winningLotto.compareLoto(lotto);
            totalReward += rank.getReward();
        }
        totalReward = totalReward / lottolist.size() * LottoMachine.LOTTO_PRICE;
        return totalReward;
    }
}
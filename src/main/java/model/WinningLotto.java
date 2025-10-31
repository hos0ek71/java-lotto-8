package model;

import javax.swing.LookAndFeel;

public class WinningLotto {
    private final Lotto winNum;
    private final int bonusNum;

    public WinningLotto(Lotto winNum, int bonusNum) {
        this.winNum= winNum;
        this.bonusNum = bonusNum;
    }

    public Ranking compareLoto(Lotto userLotto) {
        int matchCount= userLotto.countMatch(winNum.getNumbers());
        boolean matchBonus = userLotto.getNumbers().contains(bonusNum);
        return Ranking.valueOf(matchCount,matchBonus);
    }

}

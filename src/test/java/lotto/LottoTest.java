package lotto;

import java.util.Map;
import model.Lotto;
import model.LottoMachine;
import model.Ranking;
import model.ResultCaculator;
import model.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @DisplayName("로또 번호 6개가 생성되는지 테스트 한다.")
    @Test
    void 로또_번호는_6개가_생성되어야_한다() {
        List<Integer> generateSixNumbers = Lotto.generateLotoNum();
        assertThat(generateSixNumbers).hasSize(6);
    }

    @DisplayName("로또 번호는 1부터 45 사이어야 한다.")
    @Test
    void 로또_번호는_1부터_45_사이어야_한다(){
       List<Integer> betweenNumbers= Lotto.generateLotoNum();
       assertThat(betweenNumbers).allMatch(num -> num >= 1 && num <= 45);
    }
    @DisplayName("로또 머신 기능 테스트")
    @Test
    void 로또_머신_테스트() {
        LottoMachine testMachine = new LottoMachine(6000);
        List<Lotto> tickets = testMachine.getTickets();
        assertThat(tickets).hasSize(6);
    }
    @DisplayName("로또 당첨번호와 뽑힌번호 비교해 순위를 판별하는 기능 테스트")
    @Test
    void 로또_당첨번호와_무작위번호를_비교한다(){
        Lotto winning = new Lotto(List.of(1,2,3,4,5,6));
        WinningLotto win = new WinningLotto(winning, 7);
        Lotto user = new Lotto(List.of(1,2,3,4,5,7));
        Ranking result  = win.compareLoto(user);
        assertThat(result).isEqualTo(Ranking.SECOND);
    }
    @DisplayName("당첨된 로또들의 수익을 계산한다.")
    @Test
    void 당첨된_로또들의_수익률을_계산한다() {
        // given
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));  // 당첨번호
        WinningLotto win = new WinningLotto(winning, 7);       // 보너스번호 7

        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7))  // 5개 + 보너스번호 일치 → 2등 예상
        );
        double revenue = ResultCaculator.earningRate(userLottos, win);
        assertThat(revenue).isEqualTo(3_000_000);
    }

    @DisplayName("당첨 통계들을 계산하는 테스트")
    @Test
    void 당첨_통계들을_계산한다() {
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));  // 당첨번호
        WinningLotto win = new WinningLotto(winning, 7);       // 보너스번호 7
        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7))  // 5개 + 보너스번호 일치 → 2등 예상
        );
        Map<Ranking, Integer> statistics= ResultCaculator.statisticalCalculation(userLottos,win);

        assertThat(statistics.get(Ranking.SECOND)).isEqualTo(1); //2등 이기때문에 1개 반환됨
        assertThat(statistics.getOrDefault(Ranking.FIRST,0)).isEqualTo(0); // 1~5등이 있는지 확인하고 없으면 0으로 초기화
        assertThat(statistics.getOrDefault(Ranking.THIRD,0)).isEqualTo(0);
        assertThat(statistics.getOrDefault(Ranking.FOURTH,0)).isEqualTo(0);
        assertThat(statistics.getOrDefault(Ranking.FIFTH,0)).isEqualTo(0);
    }


}

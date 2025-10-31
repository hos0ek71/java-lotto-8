package lotto;

import model.Lotto;
import model.LottoMachine;
import model.Ranking;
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
}

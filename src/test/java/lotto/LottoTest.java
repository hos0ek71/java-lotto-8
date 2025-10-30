package lotto;

import model.Lotto;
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
}

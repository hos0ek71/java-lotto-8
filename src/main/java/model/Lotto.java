package model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;
    private static final int LOTTO_NUMBER_COUNT = 6;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        long uniqueLottoNum = numbers.stream().distinct().count();
        if (uniqueLottoNum != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 중복되지 않아야합니다. .");
        }
    }

    public static List<Integer> generateLotoNum() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6).stream().sorted().collect(Collectors.toList());
    }

    public int countMatch(List<Integer> winningNum){
        return (int) numbers.stream().filter(winningNum::contains).count();
    }

    public List<Integer> getNumbers(){
        return numbers;
    }



}

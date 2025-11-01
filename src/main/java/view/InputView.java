package view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import model.Lotto;
import model.LottoMachine;

public class InputView {

    private static final int LOTTO_SIZE = 6;
    public static int inputPurchase() {

        System.out.println("구입금액을 입력해 주세요.");
        String purchase = Console.readLine();
        if (!isNumber(purchase) || !IsdivideUp(purchase)) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 숫자이어야하고 1000단위로 떨어저야 합니다..");
        }
        return Integer.parseInt(purchase);


    }

    public static List<Integer> inputWinNumber() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String[] input = Console.readLine().split(",");
        if (!Isrange(input)) {
            throw new IllegalArgumentException("[ERROR] 범위는 1이상 45 이하여야 합니다.");
        }

        if (!maxNum(input)) {
            throw new IllegalArgumentException("[ERROR] 6가지 숫자를 입력해주세요 ");
        }
        if(!isDuplication(input)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되지 않아야 합니다.");
        }

        return Arrays.stream(input)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public static int inputBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String bonusNum= Console.readLine();

        if(!isNumber(bonusNum)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 양의 정수이어야 합니다.");
        }

        if (!Isrange(Integer.parseInt(bonusNum))) {
            throw new IllegalArgumentException("[ERROR] 범위는 1이상 45 이하여야 합니다.");
        }

        return Integer.parseInt(bonusNum);
    }

    public static boolean isNumber(String purchase) {
        return purchase != null && purchase.matches("\\d+");
    }

    public static boolean IsdivideUp(String purchase) {
        int intPurchase = Integer.parseInt(purchase);
        if (intPurchase % LottoMachine.LOTTO_PRICE == 0) {
            return true;
        }
        return false;
    }

    public static boolean Isrange(String[] range) {
        for(String ranges : range) {
            int isrange = Integer.parseInt(ranges);
            if(isrange >= 1 && isrange <= 45) {
                return true;
            }
        }
        return false;
    }
    public static boolean Isrange(int number) {
        return number >= 1 && number <= 45;
    }


    public static boolean maxNum(String[] maxnum) {
        return maxnum.length == LOTTO_SIZE;
    }

    public static boolean isDuplication(String[] duplication) {
        List<Integer> duplications = Arrays.stream(duplication)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        return duplications.size() == duplications.stream().distinct().count();
    }



}

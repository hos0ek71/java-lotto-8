package view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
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
        return Arrays.stream(input)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public static int inputBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        return Integer.parseInt(Console.readLine());
    }

    public static boolean isNumber(String purchase) {
        return purchase != null && purchase.matches("\\d+");
    }

    public static boolean IsdivideUp(String purchase) {
        int intPurchase = Integer.parseInt(purchase);
        if (intPurchase % 1000 == 0) {
            return true;
        }
        return false;
    }


}

package controller;

import java.util.List;
import java.util.Map;
import model.Lotto;
import model.LottoMachine;
import model.Ranking;
import model.ResultCaculator;
import model.WinningLotto;
import view.InputView;
import view.OutputView;

public class LotoController {
    public static void run () {
        int amount = 0;
        while (true) {
            try {
                amount = InputView.inputPurchase();
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        LottoMachine lottoMachine = new LottoMachine(amount);
        List<Lotto> tickets= lottoMachine.getTickets();
        OutputView.printlnLottoNum(tickets);

        List<Integer> winningNumbers = InputView.inputWinNumber();
        int bonusNumber = InputView.inputBonusNumber();

        WinningLotto winningLotto = new WinningLotto(new Lotto(winningNumbers), bonusNumber);
        double rate = ResultCaculator.earningRate(tickets, winningLotto);
        Map<Ranking,Integer> statisc= ResultCaculator.statisticalCalculation(lottoMachine.getTickets(), winningLotto);
        OutputView.printlnStatics(statisc);
        OutputView.printResult(rate);

    }
}

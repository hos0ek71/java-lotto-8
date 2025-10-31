package model;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    public static final int LOTTO_PRICE = 1000;
    private final int purchaseAmount;
    private final List<Lotto> tickets = new ArrayList<>();

    public LottoMachine(int purchaseAmount){
    this.purchaseAmount= purchaseAmount;
    generateTickets();
    }


    public void generateTickets(){
       int ticketCount = purchaseAmount / LOTTO_PRICE;
       for(int i = 0; i < ticketCount; i++){
           tickets.add(new Lotto(Lotto.generateLotoNum()));
       }
    }

    public List<Lotto> getTickets(){
        return tickets;
    }



}

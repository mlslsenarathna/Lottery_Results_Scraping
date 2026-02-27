package org.example;
import org.example.model.dto.LotteryResults;
import org.example.service.LotteryService;


public class Main {


    public static void main(String[] args) {
        LotteryService lotteryService=new LotteryService();

        System.out.println("--- Fetching NLB ---");
        System.out.println("Govisetha Today");
        LotteryResults  lotteryResults=lotteryService.scrapeNlbResults("govisetha");
        System.out.println(lotteryResults.toString());
        lotteryService.saveLotteryResults(lotteryResults);

    }
}
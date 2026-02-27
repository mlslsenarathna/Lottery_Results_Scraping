package org.example.service;

import org.example.model.dto.LotteryResults;
import org.example.model.entity.LotteryEntity;
import org.example.model.repository.LotteryRepository;
import org.example.model.repository.impl.LotteryRepositoryImpl;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.modelmapper.ModelMapper;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LotteryService {
    LotteryRepository lotteryRepository=new LotteryRepositoryImpl();
    ModelMapper mapper=new ModelMapper();


    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0";


    private static Map<String, String> getBypassCookies(String url) throws IOException {
        Connection.Response res = Jsoup.connect(url)
                .userAgent(USER_AGENT)
                .timeout(10000)
                .execute();

        String html = res.body();
        Pattern pattern = Pattern.compile("setCookie\\(['\"]([^'\"]+)['\"],['\"]([^'\"]+)['\"],\\d+\\)");
        Matcher matcher = pattern.matcher(html);

        Map<String, String> cookies = new HashMap<>(res.cookies());
        if (matcher.find()) {
            cookies.put(matcher.group(1), matcher.group(2));
        }
        return cookies;
    }


    public static LotteryResults scrapeNlbResults(String lotterySlug) {
        String url = "https://www.nlb.lk/results/" + lotterySlug.toLowerCase();
        LotteryResults lotteryResults=null;
        try {
            Map<String, String> cookies = getBypassCookies("https://www.nlb.lk/lotteries");

            Document document = Jsoup.connect(url)
                    .userAgent(USER_AGENT)
                    .cookies(cookies)
                    .get();

            Elements rows = document.select("table tbody tr");
            int count = 0;
            for (Element row : rows) {
                if (count >= 1) break;
                Elements colums = row.select("td");
                if (colums.size() >= 2) {
                    String drawNo = colums.get(0).select("b").text();
                    String date = colums.get(0).text().replace(drawNo, "").trim();

                    Elements liTags = colums.get(1).select("ol.B li");
                    String letter = liTags.select(".Letter").text();
                    List<String> nums = liTags.eachText();
                    nums.remove(letter);
                    lotteryResults=new LotteryResults(
                            "Govisetha",
                            date,
                            drawNo,
                            letter+" "+nums
                    );
                    System.out.printf("NLB Draw: %s | Date: %s | Letter: %s | Numbers: %s%n", drawNo, date, letter, nums);
                    count++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lotteryResults;
    }
    public void saveLotteryResults(LotteryResults lotteryResults) {
        lotteryRepository.registrationResults(mapper.map(lotteryResults,LotteryEntity.class));
    }
}

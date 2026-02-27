package org.example.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LotteryResults {
    private String name;
    private String date;
    private String drawNo;
    private String results;
}

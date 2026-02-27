package org.example.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "lottery_results_mlsls")
public class LotteryEntity {
    private String name;
    @Id
    private String date;
    private String drawNo;
    private String results;
}

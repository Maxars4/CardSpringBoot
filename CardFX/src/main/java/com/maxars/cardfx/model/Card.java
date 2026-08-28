package com.maxars.cardfx.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
@Data
public class Card {
    private int id;
    @NonNull
    private String question;
    @NonNull
    private String answer;
    private Category category;
    @JsonFormat(pattern = "yyyy-MM-dd", shape = JsonFormat.Shape.STRING)
    private LocalDate creationDate = LocalDate.now();
}

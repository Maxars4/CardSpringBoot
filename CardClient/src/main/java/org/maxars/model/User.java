package org.maxars.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;


import java.time.LocalDate;

@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
@Data
public class User {
    private long id;
    @NonNull
    private String login;
    @NonNull
    private String password;
    @NonNull
    private String name;
    @JsonFormat(pattern = "yyyy-MM-dd", shape = JsonFormat.Shape.STRING)
    private LocalDate regDate = LocalDate.now();
}

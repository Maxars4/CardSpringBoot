package com.maxars.cardfx.model;

import lombok.*;

@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
@Data
public class Category {
    private int id;
    @NonNull
    private String name;
    private User user;




}

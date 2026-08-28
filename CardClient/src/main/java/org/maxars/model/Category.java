package org.maxars.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Category {
    private long id;

    @NonNull
    private String name;

    private User user;


}

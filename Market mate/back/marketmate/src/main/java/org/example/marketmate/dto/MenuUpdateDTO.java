package org.example.marketmate.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuUpdateDTO {
    private String menuId;
    private String menuName;
    private Integer price;
    private String menuDescription;
    private String menuImage;
}

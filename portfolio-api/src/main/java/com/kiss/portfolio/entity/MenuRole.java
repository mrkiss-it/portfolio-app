package com.kiss.portfolio.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("menu_roles")
@Data
public class MenuRole {
    @Id
    private String id;
    private String menuId;
    private String roleId;
}

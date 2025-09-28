package com.kiss.portfolio.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document("menus")
@Data
public class Menu {
    @Id
    private String id;
    private String name;
    private String path;
    private String icon;
    private String parentId;
    private Integer sortOrder;

    @Transient
    private List<Menu> children = new ArrayList<>();
}

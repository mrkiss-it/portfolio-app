package com.kiss.portfolio.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("roles")
@Data
public class Role {
    @Id
    private String id;
    private String name;
    private String description;
}
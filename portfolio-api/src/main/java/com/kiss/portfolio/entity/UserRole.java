package com.kiss.portfolio.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("user_roles")
@Data
public class UserRole {
    @Id
    private String id;
    private String userId;
    private String roleId;
}

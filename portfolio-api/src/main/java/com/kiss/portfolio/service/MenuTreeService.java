package com.kiss.portfolio.service;

import com.kiss.portfolio.entity.Menu;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.function.Suppliers;
import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MenuTreeService {

    private final MongoTemplate mongoTemplate;

    public MenuTreeService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public List<Menu> getMenuTreeByUser(String userId) {
        // 1. Aggregation pipeline để lấy menus theo userId
        Aggregation agg = Aggregation.newAggregation(
                Aggregation.match(Criteria.where("_id").is(userId)),
                Aggregation.lookup("user_roles", "_id", "userId", "userRoles"),
                Aggregation.unwind("userRoles"),
                Aggregation.lookup("menu_roles", "userRoles.roleId", "roleId", "menuRoles"),
                Aggregation.unwind("menuRoles"),
                Aggregation.lookup("menus", "menuRoles.menuId", "_id", "menu"),
                Aggregation.unwind("menu"),
                Aggregation.group("_id").addToSet("menu").as("menus")
        );

        AggregationResults<Document> results = mongoTemplate.aggregate(agg, "users", Document.class);

        if (!results.iterator().hasNext()) {
            return Collections.emptyList();
        }

        // 2. Parse document thành danh sách Menu
        Document doc = results.iterator().next();
        List<Document> menuDocs = (List<Document>) doc.get("menus");

        List<Menu> menus = menuDocs.stream()
                .map(d -> {
                    Menu m = new Menu();
                    m.setId(d.getString("_id"));
                    m.setName(d.getString("name"));
                    m.setPath(d.getString("path"));
                    m.setIcon(d.getString("icon"));
                    m.setParentId(d.getString("parentId"));
                    m.setSortOrder(d.getInteger("sortOrder", 0));
                    return m;
                })
                .toList();

        // 3. Build cây menu trong Java
        return buildMenuTree(menus);
    }

    private List<Menu> buildMenuTree(List<Menu> menus) {
        Map<String, Menu> map = new HashMap<>();
        menus.forEach(m -> {
            m.setChildren(new ArrayList<>());
            map.put(m.getId(), m);
        });

        List<Menu> roots = new ArrayList<>();
        for (Menu m : menus) {
            if (m.getParentId() != null && map.containsKey(m.getParentId())) {
                map.get(m.getParentId()).getChildren().add(m);
            } else {
                roots.add(m);
            }
        }

        sortMenu(roots);
        return roots;
    }

    private void sortMenu(List<Menu> menus) {
        menus.sort(Comparator.comparingInt(m -> m.getSortOrder() == null ? 0 : m.getSortOrder()));
        menus.forEach(m -> sortMenu(m.getChildren()));
    }
}


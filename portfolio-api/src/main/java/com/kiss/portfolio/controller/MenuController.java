package com.kiss.portfolio.controller;

import com.kiss.portfolio.entity.Menu;
import com.kiss.portfolio.service.MenuService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
public class MenuController {
    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/{userId}")
    public List<Menu> getMenus(@PathVariable String userId) {
        return menuService.getMenusByUser(userId);
    }
}

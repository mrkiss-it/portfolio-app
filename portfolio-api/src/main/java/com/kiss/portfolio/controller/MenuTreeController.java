package com.kiss.portfolio.controller;

import com.kiss.portfolio.entity.Menu;
import com.kiss.portfolio.service.MenuTreeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menus/tree")
@CrossOrigin(origins = "*")
public class MenuTreeController {

    private final MenuTreeService menuTreeService;

    public MenuTreeController(MenuTreeService menuTreeService) {
        this.menuTreeService = menuTreeService;
    }

    @GetMapping("/{userId}")
    public List<Menu> getMenuTree(@PathVariable String userId) {
        return menuTreeService.getMenuTreeByUser(userId);
    }
}


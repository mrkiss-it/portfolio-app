package com.kiss.portfolio.service;

import com.kiss.portfolio.entity.Menu;
import com.kiss.portfolio.entity.MenuRole;
import com.kiss.portfolio.entity.UserRole;
import com.kiss.portfolio.repository.MenuRepository;
import com.kiss.portfolio.repository.MenuRoleRepository;
import com.kiss.portfolio.repository.UserRepository;
import com.kiss.portfolio.repository.UserRoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {
    private final UserRepository userRepo;
    private final UserRoleRepository userRoleRepo;
    private final MenuRepository menuRepo;
    private final MenuRoleRepository menuRoleRepo;

    public MenuService(UserRepository userRepo, UserRoleRepository userRoleRepo,
            MenuRepository menuRepo, MenuRoleRepository menuRoleRepo) {
        this.userRepo = userRepo;
        this.userRoleRepo = userRoleRepo;
        this.menuRepo = menuRepo;
        this.menuRoleRepo = menuRoleRepo;
    }

    public List<Menu> getMenusByUser(String userId) {
        userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 1. Lấy roles của user
        List<UserRole> userRoles = userRoleRepo.findByUserId(userId);
        List<String> roleIds = userRoles.stream().map(UserRole::getRoleId).toList();

        // 2. Lấy menuIds theo roles
        List<MenuRole> menuRoles = menuRoleRepo.findByRoleIdIn(roleIds);
        List<String> menuIds = menuRoles.stream().map(MenuRole::getMenuId).toList();

        // 3. Trả về danh sách menu
        return menuRepo.findAllById(menuIds);
    }
}

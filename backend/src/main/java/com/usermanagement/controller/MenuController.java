package com.usermanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.usermanagement.common.Result;
import com.usermanagement.entity.Menu;
import com.usermanagement.service.MenuService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单管理控制器
 */
@RestController
@RequestMapping("/api/menus")
@CrossOrigin(origins = "*")
public class MenuController {

    private static final Logger logger = LoggerFactory.getLogger(MenuController.class);

    @Autowired
    private MenuService menuService;

    /**
     * 获取所有菜单（树形结构）
     */
    @GetMapping("/tree")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Result<List<Menu>> getMenuTree() {
        try {
            List<Menu> menus = menuService.list();
            return Result.success(menus);
        } catch (Exception e) {
            logger.error("获取菜单树失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 分页查询菜单列表
     */
    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Result<Page<Menu>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name) {
        try {
            Page<Menu> menuPage = new Page<>(page, size);
            LambdaQueryWrapper<Menu> wrapper = new LambdaQueryWrapper<>();

            if (name != null && !name.isEmpty()) {
                wrapper.like(Menu::getName, name);
            }

            wrapper.orderByAsc(Menu::getSort);
            Page<Menu> result = menuService.page(menuPage, wrapper);

            return Result.success(result);
        } catch (Exception e) {
            logger.error("查询菜单列表失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询菜单
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Result<Menu> getById(@PathVariable Long id) {
        try {
            Menu menu = menuService.getById(id);
            return Result.success(menu);
        } catch (Exception e) {
            logger.error("查询菜单失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 创建菜单
     */
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Result<Void> create(@RequestBody Menu menu) {
        try {
            menuService.save(menu);
            return Result.success();
        } catch (Exception e) {
            logger.error("创建菜单失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新菜单
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Result<Void> update(@PathVariable Long id, @RequestBody Menu menu) {
        try {
            menu.setId(id);
            menuService.updateById(menu);
            return Result.success();
        } catch (Exception e) {
            logger.error("更新菜单失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除菜单
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Result<Void> delete(@PathVariable Long id) {
        try {
            menuService.removeById(id);
            return Result.success();
        } catch (Exception e) {
            logger.error("删除菜单失败", e);
            return Result.error(e.getMessage());
        }
    }
}

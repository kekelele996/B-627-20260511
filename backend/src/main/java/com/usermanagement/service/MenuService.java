package com.usermanagement.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.usermanagement.entity.Menu;
import com.usermanagement.mapper.MenuMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 菜单服务实现类
 */
@Service
public class MenuService extends ServiceImpl<MenuMapper, Menu> {

    private static final Logger logger = LoggerFactory.getLogger(MenuService.class);

    /**
     * 获取树形菜单结构
     */
    public List<Menu> getMenuTree() {
        logger.info("获取菜单树");

        // 获取所有菜单
        List<Menu> allMenus = this.list();

        // 构建树形结构（只返回顶级菜单，前端自行构建树）
        return allMenus.stream()
                .filter(menu -> menu.getParentId() == 0)
                .collect(Collectors.toList());
    }
}

package com.usermanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.usermanagement.entity.Menu;
import org.apache.ibatis.annotations.Mapper;

/**
 * 菜单Mapper接口
 */
@Mapper
public interface MenuMapper extends BaseMapper<Menu> {
}

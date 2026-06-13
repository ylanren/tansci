package com.tansci.mapper.system;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tansci.domain.system.RepairOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @path：com.tansci.mapper.system.RepairOrderMapper.java
 * @className：RepairOrderMapper.java
 * @description：报修单
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
@Mapper
public interface RepairOrderMapper extends BaseMapper<RepairOrder> {

    Page<RepairOrder> page(Page page, @Param("dto") RepairOrder dto);

}

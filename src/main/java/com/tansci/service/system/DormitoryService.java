package com.tansci.service.system;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tansci.domain.system.Dormitory;

import java.util.List;

/**
 * @path：com.tansci.service.system.DormitoryService.java
 * @className：DormitoryService.java
 * @description：宿舍信息
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
public interface DormitoryService extends IService<Dormitory> {

    IPage<Dormitory> page(Page page, Dormitory dormitory);

    List<Dormitory> list(Dormitory dormitory);

    boolean save(Dormitory dormitory);

    boolean update(Dormitory dormitory);

    boolean del(Long id);

}

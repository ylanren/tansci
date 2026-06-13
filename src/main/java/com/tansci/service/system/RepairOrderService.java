package com.tansci.service.system;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tansci.domain.system.RepairOrder;

/**
 * @path：com.tansci.service.system.RepairOrderService.java
 * @className：RepairOrderService.java
 * @description：报修单
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
public interface RepairOrderService extends IService<RepairOrder> {

    IPage<RepairOrder> page(Page page, RepairOrder dto);

    boolean save(RepairOrder repairOrder);

    boolean update(RepairOrder repairOrder);

    boolean updateStatus(RepairOrder repairOrder);

    boolean del(Long id);

}

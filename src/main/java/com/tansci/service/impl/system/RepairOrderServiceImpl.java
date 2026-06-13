package com.tansci.service.impl.system;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tansci.common.constant.Constants;
import com.tansci.domain.system.RepairOrder;
import com.tansci.mapper.system.RepairOrderMapper;
import com.tansci.service.system.RepairOrderService;
import com.tansci.utils.SecurityUserUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @path：com.tansci.service.impl.system.RepairOrderServiceImpl.java
 * @className：RepairOrderServiceImpl.java
 * @description：报修单
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
@Slf4j
@Service
public class RepairOrderServiceImpl extends ServiceImpl<RepairOrderMapper, RepairOrder> implements RepairOrderService {

    @Override
    public IPage<RepairOrder> page(Page page, RepairOrder dto) {
        return this.baseMapper.page(page, dto);
    }

    @Transactional
    @Override
    public boolean save(RepairOrder repairOrder) {
        // 生成报修单编号：REP + 时间戳 + 4位随机数
        String orderNo = "REP" + System.currentTimeMillis();
        repairOrder.setOrderNo(orderNo);
        repairOrder.setUserId(SecurityUserUtils.getUser().getId());
        repairOrder.setStatus(Constants.NOT_DEL_FALG); // 0=待处理
        repairOrder.setCreateTime(LocalDateTime.now());
        int row = this.baseMapper.insert(repairOrder);
        return row > 0;
    }

    @Transactional
    @Override
    public boolean update(RepairOrder repairOrder) {
        repairOrder.setUpdateTime(LocalDateTime.now());
        int row = this.baseMapper.updateById(repairOrder);
        return row > 0;
    }

    @Transactional
    @Override
    public boolean updateStatus(RepairOrder repairOrder) {
        RepairOrder order = this.baseMapper.selectById(repairOrder.getId());
        if (Objects.isNull(order)) {
            return false;
        }
        order.setStatus(repairOrder.getStatus());
        // 如果状态为已完成，填写处理人和处理时间
        if (Objects.equals(2, repairOrder.getStatus())) {
            order.setHandlerId(SecurityUserUtils.getUser().getId());
            order.setHandleResult(repairOrder.getHandleResult());
            order.setHandleTime(LocalDateTime.now());
        }
        // 如果状态为处理中，记录处理人
        if (Objects.equals(1, repairOrder.getStatus())) {
            order.setHandlerId(SecurityUserUtils.getUser().getId());
        }
        order.setUpdateTime(LocalDateTime.now());
        int row = this.baseMapper.updateById(order);
        return row > 0;
    }

    @Transactional
    @Override
    public boolean del(Long id) {
        int row = this.baseMapper.deleteById(id);
        return row > 0;
    }

}

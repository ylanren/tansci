package com.tansci.service.impl.system;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tansci.domain.system.Dormitory;
import com.tansci.mapper.system.DormitoryMapper;
import com.tansci.service.system.DormitoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * @path：com.tansci.service.impl.system.DormitoryServiceImpl.java
 * @className：DormitoryServiceImpl.java
 * @description：宿舍信息
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
@Slf4j
@Service
public class DormitoryServiceImpl extends ServiceImpl<DormitoryMapper, Dormitory> implements DormitoryService {

    @Override
    public IPage<Dormitory> page(Page page, Dormitory dormitory) {
        LambdaQueryWrapper<Dormitory> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.like(Objects.nonNull(dormitory.getBuildingNo()), Dormitory::getBuildingNo, dormitory.getBuildingNo())
                .like(Objects.nonNull(dormitory.getRoomNo()), Dormitory::getRoomNo, dormitory.getRoomNo())
                .eq(Objects.nonNull(dormitory.getStatus()), Dormitory::getStatus, dormitory.getStatus())
                .eq(Objects.nonNull(dormitory.getDormType()), Dormitory::getDormType, dormitory.getDormType())
                .orderByDesc(Dormitory::getCreateTime);
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<Dormitory> list(Dormitory dormitory) {
        LambdaQueryWrapper<Dormitory> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.like(Objects.nonNull(dormitory.getBuildingNo()), Dormitory::getBuildingNo, dormitory.getBuildingNo())
                .like(Objects.nonNull(dormitory.getRoomNo()), Dormitory::getRoomNo, dormitory.getRoomNo())
                .eq(Objects.nonNull(dormitory.getStatus()), Dormitory::getStatus, dormitory.getStatus())
                .eq(Objects.nonNull(dormitory.getDormType()), Dormitory::getDormType, dormitory.getDormType())
                .orderByDesc(Dormitory::getCreateTime);
        return this.baseMapper.selectList(queryWrapper);
    }

    @Transactional
    @Override
    public boolean save(Dormitory dormitory) {
        dormitory.setCreateTime(LocalDateTime.now());
        int row = this.baseMapper.insert(dormitory);
        return row > 0;
    }

    @Transactional
    @Override
    public boolean update(Dormitory dormitory) {
        dormitory.setUpdateTime(LocalDateTime.now());
        int row = this.baseMapper.updateById(dormitory);
        return row > 0;
    }

    @Transactional
    @Override
    public boolean del(Long id) {
        int row = this.baseMapper.deleteById(id);
        return row > 0;
    }

}

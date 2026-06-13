package com.tansci.controller.system;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tansci.common.WrapMapper;
import com.tansci.common.Wrapper;
import com.tansci.common.annotation.Log;
import com.tansci.common.constant.Constants;
import com.tansci.domain.system.RepairOrder;
import com.tansci.service.system.RepairOrderService;
import com.tansci.utils.SecurityUserUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * @path：com.tansci.controller.system.RepairOrderController.java
 * @className：RepairOrderController.java
 * @description：报修单
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
@Slf4j
@RestController
@RequestMapping("/repair")
@Api(value = "repair", tags = "报修单")
public class RepairOrderController {

    @Autowired
    private RepairOrderService repairOrderService;

    @ApiOperation(value = "报修单分页", notes = "报修单分页")
    @Log(modul = "报修-报修单分页", type = Constants.SELECT, desc = "报修单分页")
    @GetMapping("/page")
    public Wrapper<IPage<RepairOrder>> page(Page page, RepairOrder dto) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, repairOrderService.page(page, dto));
    }

    @ApiOperation(value = "我的报修单", notes = "我的报修单")
    @Log(modul = "报修-我的报修单", type = Constants.SELECT, desc = "我的报修单")
    @GetMapping("/my")
    public Wrapper<IPage<RepairOrder>> my(Page page, RepairOrder dto) {
        dto.setUserId(SecurityUserUtils.getUser().getId());
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, repairOrderService.page(page, dto));
    }

    @ApiOperation(value = "报修单详情", notes = "报修单详情")
    @Log(modul = "报修-报修单详情", type = Constants.SELECT, desc = "报修单详情")
    @GetMapping("/detail/{id}")
    public Wrapper<RepairOrder> detail(@PathVariable Long id) {
        RepairOrder order = repairOrderService.getById(id);
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, order);
    }

    @ApiOperation(value = "提交报修单", notes = "提交报修单")
    @Log(modul = "报修-提交报修单", type = Constants.INSERT, desc = "提交报修单")
    @PostMapping("/save")
    public Wrapper<Boolean> save(@RequestBody RepairOrder repairOrder) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, repairOrderService.save(repairOrder));
    }

    @ApiOperation(value = "修改报修单", notes = "修改报修单")
    @Log(modul = "报修-修改报修单", type = Constants.UPDATE, desc = "修改报修单")
    @PostMapping("/update")
    public Wrapper<Boolean> update(@RequestBody RepairOrder repairOrder) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, repairOrderService.update(repairOrder));
    }

    @ApiOperation(value = "修改报修单状态", notes = "修改报修单状态")
    @Log(modul = "报修-修改报修单状态", type = Constants.UPDATE, desc = "修改报修单状态")
    @PostMapping("/status")
    public Wrapper<Boolean> updateStatus(@RequestBody RepairOrder repairOrder) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, repairOrderService.updateStatus(repairOrder));
    }

    @ApiOperation(value = "删除报修单", notes = "删除报修单")
    @Log(modul = "报修-删除报修单", type = Constants.DELETE, desc = "删除报修单")
    @GetMapping("/del")
    public Wrapper<Boolean> del(@RequestParam Long id) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, repairOrderService.del(id));
    }

}

package com.tansci.controller.system;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tansci.common.WrapMapper;
import com.tansci.common.Wrapper;
import com.tansci.common.annotation.Log;
import com.tansci.common.constant.Constants;
import com.tansci.domain.system.Dormitory;
import com.tansci.service.system.DormitoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @path：com.tansci.controller.system.DormitoryController.java
 * @className：DormitoryController.java
 * @description：宿舍信息
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
@Slf4j
@RestController
@RequestMapping("/dormitory")
@Api(value = "dormitory", tags = "宿舍信息")
public class DormitoryController {

    @Autowired
    private DormitoryService dormitoryService;

    @ApiOperation(value = "宿舍分页", notes = "宿舍分页")
    @Log(modul = "宿舍-宿舍分页", type = Constants.SELECT, desc = "宿舍分页")
    @GetMapping("/page")
    public Wrapper<IPage<Dormitory>> page(Page page, Dormitory dormitory) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, dormitoryService.page(page, dormitory));
    }

    @ApiOperation(value = "宿舍列表", notes = "宿舍列表")
    @Log(modul = "宿舍-宿舍列表", type = Constants.SELECT, desc = "宿舍列表")
    @GetMapping("/list")
    public Wrapper<List<Dormitory>> list(Dormitory dormitory) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, dormitoryService.list(dormitory));
    }

    @ApiOperation(value = "添加宿舍信息", notes = "添加宿舍信息")
    @Log(modul = "宿舍-添加宿舍信息", type = Constants.INSERT, desc = "添加宿舍信息")
    @PostMapping("/save")
    public Wrapper<Boolean> save(@RequestBody Dormitory dormitory) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, dormitoryService.save(dormitory));
    }

    @ApiOperation(value = "修改宿舍信息", notes = "修改宿舍信息")
    @Log(modul = "宿舍-修改宿舍信息", type = Constants.UPDATE, desc = "修改宿舍信息")
    @PostMapping("/update")
    public Wrapper<Boolean> update(@RequestBody Dormitory dormitory) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, dormitoryService.update(dormitory));
    }

    @ApiOperation(value = "删除宿舍信息", notes = "删除宿舍信息")
    @Log(modul = "宿舍-删除宿舍信息", type = Constants.DELETE, desc = "删除宿舍信息")
    @GetMapping("/del")
    public Wrapper<Boolean> del(@RequestParam Long id) {
        return WrapMapper.wrap(Wrapper.SUCCESS_CODE, Wrapper.SUCCESS_MESSAGE, dormitoryService.del(id));
    }

}

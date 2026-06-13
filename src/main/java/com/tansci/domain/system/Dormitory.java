package com.tansci.domain.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @path：com.tansci.domain.system.Dormitory.java
 * @className：Dormitory.java
 * @description：宿舍信息
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "dormitory")
@ApiModel(value = "宿舍信息")
public class Dormitory {

    @ApiModelProperty(value = "主键id")
    @TableId(type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "宿舍楼号")
    private String buildingNo;

    @ApiModelProperty(value = "楼层")
    private Integer floorNo;

    @ApiModelProperty(value = "宿舍号")
    private String roomNo;

    @ApiModelProperty(value = "宿舍类型：男生宿舍、女生宿舍")
    private String dormType;

    @ApiModelProperty(value = "可住人数")
    private Integer capacity;

    @ApiModelProperty(value = "已住人数")
    private Integer currentCount;

    @ApiModelProperty(value = "宿舍状态：0、正常，1、维修中，2、停用")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    private LocalDateTime updateTime;

}

package com.tansci.domain.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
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
 * @path：com.tansci.domain.system.RepairOrder.java
 * @className：RepairOrder.java
 * @description：报修单
 * @author：tanyp
 * @dateTime：2026/06/13
 * @editNote：
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "repair_order")
@ApiModel(value = "报修单")
public class RepairOrder {

    @ApiModelProperty(value = "主键id")
    @TableId(type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "报修单编号")
    private String orderNo;

    @ApiModelProperty(value = "报修学生ID")
    private String userId;

    @ApiModelProperty(value = "宿舍ID")
    private Long dormitoryId;

    @ApiModelProperty(value = "报修标题")
    private String title;

    @ApiModelProperty(value = "报修类型：水电、门窗、家具、空调、网络、其他")
    private String repairType;

    @ApiModelProperty(value = "问题描述")
    private String description;

    @ApiModelProperty(value = "联系电话")
    private String contactPhone;

    @ApiModelProperty(value = "紧急程度：0、普通，1、紧急")
    private Integer urgency;

    @ApiModelProperty(value = "报修状态：0、待处理，1、处理中，2、已完成，3、已取消")
    private Integer status;

    @ApiModelProperty(value = "处理人ID")
    private String handlerId;

    @ApiModelProperty(value = "处理结果")
    private String handleResult;

    @ApiModelProperty(value = "处理时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    private LocalDateTime handleTime;

    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "报修人名称")
    @TableField(exist = false)
    private String userName;

    @ApiModelProperty(value = "宿舍楼号")
    @TableField(exist = false)
    private String buildingNo;

    @ApiModelProperty(value = "宿舍号")
    @TableField(exist = false)
    private String roomNo;

}

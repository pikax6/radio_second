package com.radiofreq.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
 * 频段划分表
 * */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("reg_alloc")
public class RegAlloc {
    //主键ID
    @TableId(type = IdType.AUTO)
    private Long id;
    //版本ID
    private Long versionId;
    //区域代码
    private String regionCode;
    //频段起始频率
    private String freqFrom;
    //频段终止频率
    private String freqTo;
    //频率单位
    private String unit;
    //频段主要服务业务
    private String servicesText;
    //主用标记，0是，1否
    private Integer isPrimaryHint;
    //备注信息
    private String remark;
    //创建时间
    private LocalDateTime createdAt;
    //跟新时间
    private LocalDateTime updatedAt;
    //是否删除 (mybatis-plus 注解，支持自动软删除)
    @TableLogic
    private Integer isDeleted;

}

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
 * 注脚类
 * */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("reg_footnote")
public class RegFootnote {

    //主键ID
    @TableId(type = IdType.AUTO)
    private Long id;

    //版本号
    private Long versionId;

    //注脚编号
    private String footnoteCode;

    //注脚类型(ITU、CHN)
    private String footnoteType;

    //注脚正文
    private String text;

    //适用描述
    private String effectiveDesc;

    //创建时间
    private LocalDateTime createAt;

    //更新时间
    private LocalDateTime updateAt;

    //是否删除 (mybatis-plus 注解，支持自动软删除)
    @TableLogic
    private Integer isDeleted;
}

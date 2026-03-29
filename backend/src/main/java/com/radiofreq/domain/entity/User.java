package com.radiofreq.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
 * 用户类
 * */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("user")//表名
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;           //主键ID

    private String username;   //用户名称

    private String password;   //密码

    private String image;     //头像(需要的话)

    private Integer role;     //角色

    private Integer sex;      //性别(需要的话)

    private LocalDateTime createTime;  //创建时间

    private LocalDateTime updateTime;   //最后一次修改时间

}

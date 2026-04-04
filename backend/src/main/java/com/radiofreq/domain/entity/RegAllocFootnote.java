package com.radiofreq.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("reg_alloc_footnote")
public class RegAllocFootnote {

    //主键ID
    @TableId(type = IdType.AUTO)
    private Long Id;

    //频率划分Id
    private Long allocId;

    //注脚ID
    private Long FootnoteId;
}

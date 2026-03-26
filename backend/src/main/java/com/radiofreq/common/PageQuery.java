package com.radiofreq.common;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * 分页查询
 * */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageQuery {

    private Integer pageNo;

    private Integer pageSize;

}

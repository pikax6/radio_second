package com.radiofreq.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.radiofreq.Exception.BaseException;
import com.radiofreq.common.Result;
import com.radiofreq.domain.dto.RegAllocDTO;
import com.radiofreq.domain.entity.RegAlloc;
import com.radiofreq.mapper.RegAllocMapper;
import com.radiofreq.service.RegAllocService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RegAllocServiceImpl extends ServiceImpl<RegAllocMapper, RegAlloc> implements RegAllocService {
    //新增一个频段
    public Result addRegAlloc(RegAllocDTO regAllocDTO) {
        //构建频段
        RegAlloc regAlloc = RegAlloc.builder()
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .isDeleted(0)
                .build();
        BeanUtils.copyProperties(regAllocDTO, regAlloc);
        boolean sus = this.save(regAlloc);
        if (!sus) {
            throw new BaseException("新增失败");
        }
        return Result.success();
    }
}

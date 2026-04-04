package com.radiofreq.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.radiofreq.common.Result;
import com.radiofreq.domain.dto.RegAllocDTO;
import com.radiofreq.domain.entity.RegAlloc;

public interface RegAllocService extends IService<RegAlloc> {

    //新增一个频段
    Result addRegAlloc(RegAllocDTO regAllocDTO);
}

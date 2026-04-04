package com.radiofreq.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.radiofreq.domain.entity.RegFootnote;

public interface RegFootnoteService extends IService<RegFootnote> {

    //根据脚注编码查找脚注Id
    Long getFootnoteIdByCode(String code, Long versionId);
}

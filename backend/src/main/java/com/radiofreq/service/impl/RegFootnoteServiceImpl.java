package com.radiofreq.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.radiofreq.domain.entity.RegFootnote;
import com.radiofreq.mapper.RegFootnoteMapper;
import com.radiofreq.service.RegFootnoteService;
import org.springframework.stereotype.Service;

@Service
public class RegFootnoteServiceImpl extends ServiceImpl<RegFootnoteMapper, RegFootnote> implements RegFootnoteService {


    //根据脚注编码查找脚注Id
    public Long getFootnoteIdByCode(String code, Long versionId) {
        LambdaQueryWrapper<RegFootnote> wrapper = new LambdaQueryWrapper<RegFootnote>()
                .eq(RegFootnote::getFootnoteCode, code)
                .eq(RegFootnote::getVersionId, versionId);

        RegFootnote one = getOne(wrapper);
        return one.getId();
    }
}

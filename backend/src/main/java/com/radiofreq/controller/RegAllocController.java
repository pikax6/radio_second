package com.radiofreq.controller;

import com.radiofreq.common.Result;
import com.radiofreq.domain.dto.RegAllocDTO;
import com.radiofreq.service.RegAllocService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
 * 频段划分控制器
 * */
@RestController
@Tag(name = "频段划分相关业务")
@RequiredArgsConstructor
@RequestMapping("radiofreq/regAlloc")
public class RegAllocController {

    private final RegAllocService regAllocService;

    //新增一个频段
    @PostMapping()
    @Operation(summary = "新增一个频段")
    public Result addRegAlloc(@RequestBody RegAllocDTO regAllocDTO) {
        return regAllocService.addRegAlloc(regAllocDTO);
    }
}

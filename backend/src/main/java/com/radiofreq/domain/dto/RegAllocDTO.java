package com.radiofreq.domain.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.poi.hpsf.Decimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegAllocDTO {
    //版本ID
    private Long versionId;
    //区域代码
    private String regionCode;
    //频段起始频率
    private Decimal freqFromMhz;
    //频段终止频率
    private Decimal freqToMhz;
    //频段主要服务业务
    private String servicesText;
    //主用标记，0是，1否
    private Boolean isPrimaryHint;
    //备注信息
    private String remark;
}

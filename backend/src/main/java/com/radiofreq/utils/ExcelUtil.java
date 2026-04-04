package com.radiofreq.utils;


import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;
import com.radiofreq.domain.entity.RegAlloc;
import com.radiofreq.domain.entity.RegAllocFootnote;
import com.radiofreq.domain.entity.RegFootnote;
import com.radiofreq.service.RegAllocFootnoteService;
import com.radiofreq.service.RegAllocService;
import com.radiofreq.service.RegFootnoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;


@Slf4j
@RequiredArgsConstructor
@Component
public class ExcelUtil {

    private final RegFootnoteService regFootnoteService;

    private final RegAllocService regAllocService;

    private final RegAllocFootnoteService regAllocFootnoteService;


    /*
     *  加载无线电频率划分数据并存到数据库中
     * */
    @Transactional
    public void CSVRegAllocLoad(String fileName, Long versionId) {
        //1.读取数据
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);
             Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8);
             CSVReader csvReader = new CSVReaderBuilder(reader).withSkipLines(1).build()) {
            String[] nextline;
            int regAllocCount = 0;
            int regAllocFootnoteCount = 0;
            while ((nextline = csvReader.readNext()) != null) {
                if (nextline.length != 6) {
                    throw new RuntimeException("无线电频率划分表出现非法数据");
                }
                /*1.处理地区数据 regionCode */
                String regionCode = nextline[0];
                if (Objects.equals(regionCode, "中国内地")) {
                    regionCode = "CH_MAINLAND";
                } else if (Objects.equals(regionCode, "中国香港")) {
                    regionCode = "HK";
                } else if (Objects.equals(regionCode, "中国澳门")) {
                    regionCode = "MO";
                } else if (Objects.equals(regionCode, "国际电联3区无线电频率划分")) {
                    regionCode = "ITU_R3";
                } else {
                    throw new RuntimeException("地区出现非法数据");
                }

                /*2.处理范围数据 freqFrom freqTo */
                String[] formTo = nextline[1].split("-");
                if (formTo.length != 2) {
                    throw new RuntimeException("划分出现非法数据");
                }
                //起始频率
                String freqFrom = formTo[0];
                //终止频率
                String freqTo = formTo[1];

                /*3.处理业务数据 servicesText*/
                String servicesText = nextline[2];
                if (servicesText.isEmpty()) {
                    throw new RuntimeException("业务出现非法数据");
                }

                /*4.处理是否为主要业务  isPrimaryHint*/
                Integer isPrimaryHint = 0;
                if (servicesText.equals("（待规划）") || servicesText.equals("（未划分）")) {
                    isPrimaryHint = null;
                } else {
                    if (nextline[3].equals("是")) {
                        isPrimaryHint = 0;
                    } else if (nextline[3].equals("否")) {
                        isPrimaryHint = 1;
                    } else {
                        throw new RuntimeException("是否为主要业务标识出现非法数据");
                    }
                }

                /*5.处理单位 unit*/
                String unit = nextline[4];
                if (unit.isEmpty() || (!unit.equals("GHz") && !unit.equals("kHz") && !unit.equals("MHz"))) {
                    throw new RuntimeException("单位出现非法数据");
                }

                /*
                 * 构建RegAlloc
                 * */
                RegAlloc regAlloc = RegAlloc.builder()
                        .versionId(versionId)
                        .regionCode(regionCode)
                        .freqFrom(freqFrom)
                        .freqTo(freqTo)
                        .unit(unit)
                        .servicesText(servicesText)
                        .isPrimaryHint(isPrimaryHint)
                        .remark(null)
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .isDeleted(0)
                        .build();

                //插入数据并返回主键
                regAllocService.save(regAlloc);
                Long allocId = regAlloc.getId();
                regAllocCount++;
                /*6.处理注脚*/
                String footnotes = nextline[5];
                if (footnotes.isEmpty()) {
                    throw new RuntimeException("注脚出现非法数据");
                }
                //判断业务有没有注脚
                if (!footnotes.equals("无")) {
                    //根据 ','  进行分割
                    String[] split = footnotes.split(",");
                    ArrayList<RegAllocFootnote> regAllocFootnoteList = new ArrayList<>();
                    for (String code : split) {
//                        System.out.println(code);
                        Long footnoteId = regFootnoteService.getFootnoteIdByCode(code, versionId);
                        RegAllocFootnote regAllocFootnote = RegAllocFootnote.builder()
                                .allocId(allocId)
                                .FootnoteId(footnoteId)
                                .build();
                        regAllocFootnoteList.add(regAllocFootnote);
                    }
                    if (regAllocFootnoteList.size() != split.length) {
                        throw new RuntimeException(allocId + "频段注脚数量出错");
                    }
                    //批量插入数据
                    regAllocFootnoteService.saveBatch(regAllocFootnoteList);
                    regAllocFootnoteCount += regAllocFootnoteList.size();
                }
                //没有就进入下个循环
            }
            System.out.println("共插入频段" + regAllocCount + "条");
            System.out.println("共插入频段关联脚注" + regAllocFootnoteCount + "条");
        } catch (IOException | CsvValidationException e) {
            throw new RuntimeException(e);
        }

    }

    /*
     *  加载注脚数据并存到数据库中
     * */
    @Transactional
    public void CSVRegFootNoteLoad(String fileName, Long versionId) {
        ArrayList<RegFootnote> regFootnoteList = new ArrayList<>();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);
             Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8);
             CSVReader csvReader = new CSVReaderBuilder(reader).withSkipLines(1).build()) {
            String[] nextline;
            while ((nextline = csvReader.readNext()) != null) {
                if (nextline.length != 3) {
                    throw new RuntimeException("无线电频率脚注表出现非法数据");
                }
                /*1.处理脚注类型 footnoteType */
                String footnoteType = nextline[0];
                if (footnoteType.isEmpty() || (!footnoteType.equals("国际电信联盟") && !footnoteType.equals("中国"))) {
                    throw new RuntimeException("脚注类型出现非法数据");
                }
                if (footnoteType.equals("国际电信联盟")) {
                    footnoteType = "ITU";
                } else {
                    footnoteType = "CHN";
                }

                /*2.处理脚注编号 */
                String footnoteCode = nextline[1];
                if (footnoteCode.isEmpty()) {
                    throw new RuntimeException("脚注编码出现非法数据");
                }

                /*3.处理脚注正文*/
                String text = nextline[2];
                if (text.isEmpty()) {
                    throw new RuntimeException("脚注正文出现非法数据");
                }

                //构建RegFootnote
                RegFootnote regFootnote = RegFootnote.builder()
                        .versionId(versionId)
                        .footnoteCode(footnoteCode)
                        .footnoteType(footnoteType)
                        .text(text)
                        .effectiveDesc(null)
                        .createAt(LocalDateTime.now())
                        .updateAt(LocalDateTime.now())
                        .isDeleted(0)
                        .build();
                //加到list中
                regFootnoteList.add(regFootnote);
            }
            //批量新增
            regFootnoteService.saveBatch(regFootnoteList);
            System.out.println("新增脚注" + regFootnoteList.size() + "条");
        } catch (IOException | CsvValidationException e) {
            throw new RuntimeException(e);
        }
    }

}

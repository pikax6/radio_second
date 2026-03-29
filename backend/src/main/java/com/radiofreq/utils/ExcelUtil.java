package com.radiofreq.utils;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;

@Component
@Slf4j
@RequiredArgsConstructor
public class ExcelUtil {


    /*
     * 加载电影数据
     * */
    public void ExcelMoviesLoad() {
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("电影资源.xlsx");
        try {
            XSSFWorkbook excel = new XSSFWorkbook(in);
            XSSFSheet sheet = excel.getSheetAt(0);
           /* for (int i = 0; i < 3; i++) {
                XSSFRow row = sheet.getRow(43 + i);
                String name = row.getCell(0).getStringCellValue();
                double numericCellValue = row.getCell(1).getNumericCellValue();
                String image = String.valueOf(numericCellValue).split("\\.")[0];
                String description = row.getCell(2).getStringCellValue();
                String score = String.valueOf(row.getCell(3).getNumericCellValue());
                String comment = row.getCell(5).getStringCellValue();
                Movies build = Movies.builder()
                        .name(name)
                        .image(image)
                        .status(1)
                        .hot(1)
                        .hits(200 + i)
                        .description(description)
                        .score(Double.parseDouble(score))
                        .comment(comment)
                        .releaseTime(LocalDate.now())
                        .videoUrl("null")
                        .createTime(LocalDateTime.now())
                        .updateTime(LocalDateTime.now())
                        .build();
                System.out.println(build);
                moviesService.save(build);
            }*/
            excel.close();
            in.close();
        } catch (
                IOException e) {
            throw new RuntimeException(e);
        }
    }

    /*
     * 加载标签数据与维护与电影的关系
     * */
    public void ExcelLabelLoad() {
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("电影资源.xlsx");
        try {
            XSSFWorkbook excel = new XSSFWorkbook(in);
            XSSFSheet sheet = excel.getSheetAt(0);
            for (int i = 0; i < 3; i++) {
                //读取数据
                XSSFRow row = sheet.getRow(43 + i);
                String name = row.getCell(0).getStringCellValue();
                String stringCellValue = row.getCell(4).getStringCellValue();
                String label1 = stringCellValue.substring(0, 2);
                String label2 = stringCellValue.substring(2, 4);
                String label3 = stringCellValue.substring(4, 6);
              /*  //先查电影ID,一定存在
                LambdaQueryWrapper<Movies> queryWrapper = new LambdaQueryWrapper<Movies>()
                        .eq(Movies::getName, name);
                Long moviesId = moviesService.getOne(queryWrapper).getId();
                //再查标签Id,可能没有,没有就加
                Long labelId1 = getLabelId(label1);
                Long labelId2 = getLabelId(label2);
                Long labelId3 = getLabelId(label3);

                MovLab build1 = MovLab.builder()
                        .moviesId(moviesId)
                        .labelId(labelId1)
                        .build();
                MovLab build2 = MovLab.builder()
                        .moviesId(moviesId)
                        .labelId(labelId2)
                        .build();
                MovLab build3 = MovLab.builder()
                        .moviesId(moviesId)
                        .labelId(labelId3)
                        .build();
                movLabService.save(build1);
                movLabService.save(build2);
                movLabService.save(build3);*/
            }
            excel.close();
            in.close();
        } catch (
                IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Long getLabelId(String label1) {
        LambdaQueryWrapper<Label> queryWrapper1 = new LambdaQueryWrapper<Label>()
                .eq(Label::getName, label1);
        /*Label one1 = labelService.getOne(queryWrapper1);
        Long labelId1;
        if (one1 == null) {
            //新增
            Label newLabel = Label.builder()
                    .name(label1)
                    .categoryId(3L)
                    .hot(1)
                    .updateTime(LocalDateTime.now())
                    .createTime(LocalDateTime.now())
                    .build();
            labelService.save(newLabel);
            labelId1 = newLabel.getId();
        } else {
            labelId1 = one1.getId();
        }*/
        return null;
    }


}

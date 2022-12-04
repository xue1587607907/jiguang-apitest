package com.guiji.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import lombok.Data;

@Data
@HeadRowHeight(20) //头部高度
@ColumnWidth(20)
public class TestResult {

    @ExcelProperty(value = "模块")
    private String module;

    @ExcelProperty(value = "业务组")
    private String business="";

    @ExcelProperty(value = "场景")
    private String scenario;

    @ExcelProperty(value = "类型")
    private String type;

    @ExcelProperty(value = "地址")
    private String url;

    @ExcelProperty(value = "参数")
    private String params;

    @ExcelProperty(value = "头部")
    private String headers;

    @ExcelProperty(value = "返回结果从json提取")
    private String jsonCollect;

    @ExcelProperty(value = "返回结果正则提取")
    private String regxCollect;

    @ExcelProperty(value = "期望结果")
    private String expectedResult;

    @ExcelProperty(value = "返回结果")
    private String httpResult;

    @ExcelProperty(value = "检查结果")
    private String checkpointResult;
}

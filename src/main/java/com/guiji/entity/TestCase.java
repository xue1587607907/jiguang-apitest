package com.guiji.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestCase {

    @Excel(name = "模块")
    private String module;

    @Excel(name = "业务")
    private String business="";

    @Excel(name = "是否运行")
    private String run;

    @Excel(name = "请求方式")
    private String type;

    @Excel(name = "地址")
    private String url;

    @Excel(name = "请求参数")
    private String params;

    @Excel(name = "请求头")
    private String headers;

    @ExcelIgnore
    private boolean isAlreadyReplace;

}


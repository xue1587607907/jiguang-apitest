package com.guiji.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CaseParams {

    @Excel(name = "业务")
    private String business;

    @Excel(name = "场景")
    private String scenario;

    @Excel(name = "参数")
    private String param;

    @Excel(name = "期望结果")
    private String expectedResult;

    @Excel(name = "返回结果json提取")
    private String jsonCollect;

    @Excel(name = "返回结果正则提取")
    private String regxCollect;

}


package com.guiji.entity;
import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

@Data
public class CaseInfo {

    @Excel(name = "序号(caseId)", width = 20)
    private String caseId;

    @Excel(name = "接口模块(interface)", width = 20)
    private String interfaceModule;

    @Excel(name = "用例标题(title)", width = 20)
    private String caseTitle;

    @Excel(name = "请求头(requestHeader)", width = 20)
    private String requestHead;

    @Excel(name = "请求方式(method)", width = 20)
    private String requestMethod;

    @Excel(name = "接口地址(url)", width = 20)
    private String interfaceUrl;

    @Excel(name = "参数输入(inputParams)", width = 20)
    private String requestParams;

    @Excel(name = "期望返回结果(expected)", width = 20)
    private String expectedResult;

    @Excel(name = "提取表达式(extractExpression)", width = 20)
    private String extractExpression;

    @Excel(name = "数据库断言(DBExpect)", width = 20)
    private String dbExpect;


}

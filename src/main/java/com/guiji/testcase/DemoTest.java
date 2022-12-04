package com.guiji.testcase;

import com.alibaba.fastjson.JSON;
import com.guiji.constant.Constant;
import com.guiji.entity.CaseParams;
import com.guiji.utils.ExcelUtils;
import com.sun.xml.bind.v2.runtime.reflect.opt.Const;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description:
 * @author: Jodie
 * @time: 2022/11/19
 */
public class DemoTest {
    public static void main(String[] args) {
        List<CaseParams> caseParams = ExcelUtils.readAllData(Constant.TEST_CASE_PATH, 2, CaseParams.class);
        caseParams.forEach(System.out::println);

    }
}

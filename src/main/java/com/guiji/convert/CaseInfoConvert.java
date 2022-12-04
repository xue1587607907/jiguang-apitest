package com.guiji.convert;

import cn.afterturn.easypoi.handler.impl.ExcelDataHandlerDefaultImpl;
import com.guiji.entity.CaseInfo;

/**
 * @description:
 * @author: Jodie
 * @time: 2022/11/15
 */
public class CaseInfoConvert extends ExcelDataHandlerDefaultImpl<CaseInfo> {

    @Override
    public Object exportHandler(CaseInfo obj, String name, Object value) {
        return obj;
    }

    @Override
    public Object importHandler(CaseInfo obj, String name, Object value) {
        return super.importHandler(obj, name, value);
    }
}

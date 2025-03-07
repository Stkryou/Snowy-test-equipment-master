package vip.xiaonuo.biz.modular.report.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.modular.report.service.BizReportService;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.crm.api.CrmBigScreenApi;
import vip.xiaonuo.equipment.api.EquipmentBigScreenApi;

import java.util.*;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/3/6
 * \* Time: 19:26
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */
@Service
public class BizReportServiceImpl implements BizReportService {

    @Resource
    private CrmBigScreenApi crmBigScreenApi;

    @Resource
    private EquipmentBigScreenApi equipmentBigScreenApi;

    @Resource
    private BizUserService bizUserService;


    @Override
    public Map<String, Object> bigScreen() {
        Map<String, Object> result = new HashMap<>();

            // 获取 CRM 和设备大屏数据
        Map<String,Object> crmBigScreenData = crmBigScreenApi.getBigScreenData();
        Map<String,Object> equipmentBigScreenData = equipmentBigScreenApi.getBigScreenData();
        result.putAll(crmBigScreenData);
        result.putAll(equipmentBigScreenData);

        return result;
    }


}




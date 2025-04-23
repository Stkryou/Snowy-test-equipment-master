package vip.xiaonuo.srm.modular.bigscreenutil.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.srm.modular.bigscreenutil.service.BigScreenUtilService;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.entity.FlowPurchaserequestform;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.service.FlowPurchaserequestformService;
import vip.xiaonuo.srm.modular.purchasecontract.entity.PurchaseContract;
import vip.xiaonuo.srm.modular.purchasecontract.service.PurchaseContractService;
import vip.xiaonuo.srm.modular.supplier.entity.SrmSupplier;
import vip.xiaonuo.srm.modular.supplier.service.SrmSupplierService;

import java.math.BigDecimal;
import java.util.List;
@Service
public class BIgScreenUtilServiceImpl implements BigScreenUtilService {

    @Resource
    //采购需求申请
    private FlowPurchaserequestformService flowPurchaserequestformService;

    @Resource
    //采购合同管理
    private PurchaseContractService purchaseContractService;

    @Resource
    //供应商
    SrmSupplierService srmSupplierService;
    /**
     *获取大屏数据
     */
    @Override
    public JSONObject getData() {
        JSONObject result = new JSONObject();
        //月度签约总额对比
        JSONArray linearData = new JSONArray();
        //季度签约总额对比
        JSONArray lineData = new JSONArray();
        //年度签约总额对比
        JSONArray yearData = new JSONArray();
        //设备故障排行
//        JSONArray pieData = new JSONArray();
        //合同签订列表
        List<PurchaseContract> tableData;
        //采购入库列表
//        JSONArray purchaseData = new JSONArray();
        //商机转化率
        JSONArray conversionData = new JSONArray();
        //设备故障工时
//        JSONArray equipmentHours = new JSONArray();
        //采购需求申请表
        List<FlowPurchaserequestform> purchaseRequireData;

        //采购入库申请表
//        List<> purchaseFormatData;

        //供应商数量
        long suplierCount;

        //采购合同总额
        BigDecimal totalAmount = new BigDecimal(0);

        //大屏中心数据
        JSONArray dataLeft = new JSONArray();
        try{
            //采购需求申请表
            purchaseRequireData = flowPurchaserequestformService.getBaseMapper().selectList(new QueryWrapper<FlowPurchaserequestform>().checkSqlInjection().isNotNull("ID"));
            result.set("purchaseRequireData", purchaseRequireData);

            //采购入库申请表
//            purchaseFormatData =

            //采购合同管理
            tableData = purchaseContractService.getBaseMapper().selectList(new QueryWrapper<PurchaseContract>().checkSqlInjection().isNotNull("id"));
            result.set("tableData", tableData);


            //供应商数量
            suplierCount = srmSupplierService.getBaseMapper().selectCount(new QueryWrapper<SrmSupplier>().checkSqlInjection().isNotNull("id"));
            result.set("suplierCount", suplierCount);

            //采购合同总额
            tableData.stream().forEach(item ->{
                System.out.println(item.getAmount());
                totalAmount.add(item.getAmount());
            });
            result.set("totalAmount", totalAmount);

            //采购合同数量
            result.set("contractCount", tableData.size());

        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("获取SRM大屏数据错误");
        }

        return result;
    }
}

package vip.xiaonuo.flw.modular.bigscreenutil.service.impl;

import cn.hutool.json.JSONObject;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.modular.bigscreenutil.service.OABigScreenUtilService;
import vip.xiaonuo.flw.modular.process.result.FlwProcessResult;
import vip.xiaonuo.flw.modular.process.service.FlwProcessService;
import vip.xiaonuo.flw.modular.process.service.impl.FlwProcessServiceImpl;

import java.util.ArrayList;
import java.util.List;

@Service
public class OABIgScreenUtilServiceImplOA implements OABigScreenUtilService {

//    @Resource
//    private FlwProcessServiceImpl processServiceImpl;

    /**
     *获取大屏数据
     */
    @Override
    public JSONObject getData() {
        JSONObject result = new JSONObject();


        try{
            List<FlwProcessResult> historyProcessList = new ArrayList<>(); /**processServiceImpl.myProcessList();**/

            //历史流程
            Integer historyProcessNumber = historyProcessList.size();
            result.set("historyProcessNumber", historyProcessNumber);
            //待办理流程
//            Integer todoProcessNumber =  historyProcessList.stream().filter(e -> e.get);
//            //流程超期数
//            Integer overdueProcessNumber = historyProcessList;
//            //流程未通过数量
//            Integer denyProcessNumber = historyProcessList;

        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("获取OA大屏数据错误");
        }

        return result;
    }
}

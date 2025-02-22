package vip.xiaonuo.biz.modular.autoins.provider;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.biz.api.BizOrgApi;
import vip.xiaonuo.biz.modular.autoins.service.BizAutoinsService;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/2/22
 * \* Time: 14:01
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */
@Service
public class BizAutoinsProvider implements BizAutoinsApi {

    @Resource
    private BizAutoinsService bizAutoinsService;

    @Override
    public String getAutoIns(String insName) {
        return bizAutoinsService.getAutoIns(insName);
    }

    @Override
    public String getAutoIns(String insName, Boolean needDate) {
        return bizAutoinsService.getAutoIns(insName,needDate);
    }
}

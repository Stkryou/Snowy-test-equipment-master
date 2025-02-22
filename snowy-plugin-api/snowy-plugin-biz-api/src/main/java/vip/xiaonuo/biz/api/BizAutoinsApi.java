package vip.xiaonuo.biz.api;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/2/22
 * \* Time: 14:00
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */

public interface BizAutoinsApi {

    /**
     * 获取新的流水号
     */
    String getAutoIns(String insName);
    /**
     * 获取新的流水号
     */
    String getAutoIns(String insName,Boolean needDate);
}

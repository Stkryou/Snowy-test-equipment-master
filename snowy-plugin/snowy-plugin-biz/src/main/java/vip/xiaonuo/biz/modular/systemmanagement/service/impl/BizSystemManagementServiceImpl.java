/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.systemmanagement.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.api.SaBaseLoginUserApi;
import vip.xiaonuo.auth.core.pojo.SaBaseLoginUser;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.official.entity.BizOfficial;
import vip.xiaonuo.biz.modular.official.param.BizOfficialUserParam;
import vip.xiaonuo.biz.modular.systemmanagement.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.systemmanagement.entity.BizSystemManagement;
import vip.xiaonuo.biz.modular.systemmanagement.mapper.BizSystemManagementMapper;
import vip.xiaonuo.biz.modular.systemmanagement.service.BizSystemManagementService;

import java.util.List;

/**
 * 制度管理Service接口实现类
 *
 * @author anran
 * @date  2025/08/28 14:54
 **/
@Service
public class BizSystemManagementServiceImpl extends ServiceImpl<BizSystemManagementMapper, BizSystemManagement> implements BizSystemManagementService {


    @Resource(name = "loginUserApi")
    private SaBaseLoginUserApi loginUserApi;

    @Override
    public Page<BizSystemManagement> page(BizSystemManagementPageParam bizSystemManagementPageParam) {
        QueryWrapper<BizSystemManagement> queryWrapper = new QueryWrapper<BizSystemManagement>().checkSqlInjection();

        SaBaseLoginUser currentUser = StpLoginUserUtil.getLoginUser();

        String positionName = currentUser.getPositionName();
        if ("行政负责人".equals(positionName)) {
            queryWrapper.lambda().eq(BizSystemManagement::getCurrentState, "1");
        } else if ("总经理".equals(positionName)) {
            queryWrapper.lambda().eq(BizSystemManagement::getCurrentState, "2");
        } else {
            // 其他职位只能看到自己创建的数据
            queryWrapper.lambda().eq(BizSystemManagement::getCreateUser, currentUser.getId());
        }
        if(ObjectUtil.isAllNotEmpty(bizSystemManagementPageParam.getSortField(), bizSystemManagementPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSystemManagementPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSystemManagementPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSystemManagementPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSystemManagement::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSystemManagementAddParam bizSystemManagementAddParam) {
        BizSystemManagement bizSystemManagement = BeanUtil.toBean(bizSystemManagementAddParam, BizSystemManagement.class);

        if (ObjectUtil.isEmpty(bizSystemManagement.getCurrentState())) {
            bizSystemManagement.setCurrentState("1");
        }

        // 处理createUser为null的情况
        String createUser = bizSystemManagementAddParam.getCreateUser();
        if (ObjectUtil.isEmpty(createUser)) {
            // 如果createUser为空，则使用当前登录用户ID
            SaBaseLoginUser currentUser = StpLoginUserUtil.getLoginUser();
            createUser = currentUser.getId();
            bizSystemManagement.setCreateUser(createUser);
        }

        // 获取用户信息并设置用户名
        SaBaseLoginUser user = loginUserApi.getUserById(createUser);
        if (user == null) {
            throw new CommonException("用户不存在，用户ID: {}", createUser);
        }
        bizSystemManagement.setUserName(user.getName());
        log.debug("新增用户ID: {}"+createUser);
        System.out.println("新增用户ID: {}"+createUser);
        this.save(bizSystemManagement);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSystemManagementEditParam bizSystemManagementEditParam) {
        BizSystemManagement bizSystemManagement = this.queryEntity(bizSystemManagementEditParam.getId());
        BeanUtil.copyProperties(bizSystemManagementEditParam, bizSystemManagement);
        this.updateById(bizSystemManagement);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSystemManagementIdParam> bizSystemManagementIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSystemManagementIdParamList, BizSystemManagementIdParam::getId));
    }

    @Override
    public BizSystemManagement detail(BizSystemManagementIdParam bizSystemManagementIdParam) {
        return this.queryEntity(bizSystemManagementIdParam.getId());
    }

    @Override
    public BizSystemManagement queryEntity(String id) {
        BizSystemManagement bizSystemManagement = this.getById(id);
        if(ObjectUtil.isEmpty(bizSystemManagement)) {
            throw new CommonException("制度管理不存在，id值为：{}", id);
        }
        return bizSystemManagement;
    }

    @Override
    public BizSystemManagementUserParam getUser(String id) {
        try {
            SaBaseLoginUser user;

            if (ObjectUtil.isEmpty(id)) {
                SaBaseLoginUser currentUser = StpLoginUserUtil.getLoginUser();
                user = loginUserApi.getUserById(currentUser.getId());
            } else {
                user = loginUserApi.getUserById(id);
            }
            BizSystemManagementUserParam userInfo = new BizSystemManagementUserParam();
            userInfo.setName(user.getName());
            userInfo.setPositionName(user.getPositionName());
            return userInfo;
        } catch (Exception e) {
            throw new CommonException("获取用户信息失败: " + e.getMessage());
        }
    }


    @Override
    public void changeStatus(BizSystemManagementUpdateParam bizSystemManagementUpdateParam) {
        // 获取当前登录用户信息
        SaBaseLoginUser currentUser = StpLoginUserUtil.getLoginUser();
        String positionName = currentUser.getPositionName();

        // 查询需要更新的记录
        BizSystemManagement bizSystemManagement = this.queryEntity(bizSystemManagementUpdateParam.getId());
        // 根据职位和当前状态进行更新
        if ("行政负责人".equals(positionName) && "1".equals(bizSystemManagement.getCurrentState())) {
            bizSystemManagement.setCurrentState("2");
        } else if ("总经理".equals(positionName) && "2".equals(bizSystemManagement.getCurrentState())) {
            bizSystemManagement.setCurrentState("3");
        } else {
            throw new CommonException("当前用户无权限执行此操作或数据状态不匹配");
        }

        // 更新记录
        this.updateById(bizSystemManagement);
    }

}

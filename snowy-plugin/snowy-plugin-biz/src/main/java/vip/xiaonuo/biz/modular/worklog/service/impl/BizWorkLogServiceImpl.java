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
package vip.xiaonuo.biz.modular.worklog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.pojo.SaBaseLoginUser;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.worklog.vo.BizWorkLogSummaryVO;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.worklog.entity.BizWorkLog;
import vip.xiaonuo.biz.modular.worklog.mapper.BizWorkLogMapper;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogAddParam;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogEditParam;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogIdParam;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogPageParam;
import vip.xiaonuo.biz.modular.worklog.service.BizWorkLogService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 工作日志Service接口实现类
 *
 * @author wsx
 * @date  2025/02/13 11:31
 **/
@Service
public class BizWorkLogServiceImpl extends ServiceImpl<BizWorkLogMapper, BizWorkLog> implements BizWorkLogService {

    @Resource
    BizOrgService bizOrgService;

    @Override
    public Page<BizWorkLog> page(BizWorkLogPageParam bizWorkLogPageParam) {
        QueryWrapper<BizWorkLog> queryWrapper = new QueryWrapper<BizWorkLog>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizWorkLogPageParam.getStartDate(), bizWorkLogPageParam.getEndDate())) {
            queryWrapper.lambda().between(BizWorkLog::getWorkTime, bizWorkLogPageParam.getStartDate(), bizWorkLogPageParam.getEndDate());
        }
        String currentUserId = StpLoginUserUtil.getLoginUser().getId();
        queryWrapper.lambda().eq(BizWorkLog::getCreateUser,currentUserId);
        queryWrapper.lambda().orderByAsc(BizWorkLog::getId);
        List<BizWorkLog> list = this.list(queryWrapper);
        if(CollUtil.isEmpty(list)) {
            List<BizWorkLog> insertData = CollUtil.newArrayList();
            for (int i = 0; i < 7; i++) {
                DateTime workTime = DateUtil.offset(bizWorkLogPageParam.getStartDate(), DateField.DAY_OF_MONTH, i);
                BizWorkLog bizWorkLog = new BizWorkLog();
                bizWorkLog.setWorkTime(workTime);
                bizWorkLog.setWeek(i+1);
                insertData.add(bizWorkLog);
            }
            this.saveBatch(insertData);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(List<BizWorkLogAddParam> bizWorkLogAddParams) {
        List<BizWorkLog> bizWorkLogs = BeanUtil.copyToList(bizWorkLogAddParams, BizWorkLog.class);
        this.saveBatch(bizWorkLogs);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(List<BizWorkLogEditParam> bizWorkLogEditParam) {
        List<BizWorkLog> bizWorkLogs = BeanUtil.copyToList(bizWorkLogEditParam, BizWorkLog.class);
        this.updateBatchById(bizWorkLogs);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizWorkLogIdParam> bizWorkLogIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizWorkLogIdParamList, BizWorkLogIdParam::getId));
    }

    @Override
    public BizWorkLog detail(BizWorkLogIdParam bizWorkLogIdParam) {
        return this.queryEntity(bizWorkLogIdParam.getId());
    }

    @Override
    public BizWorkLog queryEntity(String id) {
        BizWorkLog bizWorkLog = this.getById(id);
        if(ObjectUtil.isEmpty(bizWorkLog)) {
            throw new CommonException("工作日志不存在，id值为：{}", id);
        }
        return bizWorkLog;
    }

    @Override
    public Page<BizWorkLogSummaryVO> getWorkLogSummary(BizWorkLogPageParam bizWorkLogPageParam) {
        // 分页
        Page<BizWorkLogSummaryVO> page = new Page<>(bizWorkLogPageParam.getCurrent(),bizWorkLogPageParam.getSize());
        QueryWrapper<BizWorkLog> queryWrapper  = new QueryWrapper<>();
        queryWrapper.lambda().between(BizWorkLog::getWorkTime, bizWorkLogPageParam.getStartDate(),bizWorkLogPageParam.getEndDate());

        if(ObjectUtil.isNotEmpty(bizWorkLogPageParam.getOrgId())){
            List<BizOrg> orgList = bizOrgService.list();
            List<BizOrg> bizOrgList = bizOrgService.getChildListById(orgList, bizWorkLogPageParam.getOrgId(), true);
            List<String> orgIds = CollUtil.map(bizOrgList, BizOrg::getId, true);
            if (CollUtil.isNotEmpty(orgIds)) {
                queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM SYS_USER WHERE BIZ_WORK_LOG.CREATE_USER = SYS_USER.ID AND SYS_USER.ORG_ID IN (" + String.join(",", orgIds) + "))"));
            }
        }
        queryWrapper.lambda().orderByAsc(BizWorkLog::getId);
        List<BizWorkLog> list = this.list(queryWrapper);
        if(CollUtil.isEmpty(list)) return page;
        List<String> cids = list.stream().map(BizWorkLog::getCreateUser).distinct().collect(Collectors.toList());
        ConcurrentMap<String, List<BizWorkLog>> map = list.stream().collect(Collectors.groupingByConcurrent(BizWorkLog::getCreateUser));

        // 当前页第一条数据在List中的位置
        int start = (int)((page.getCurrent() - 1) * page.getSize());
        // 当前页最后一条数据在List中的位置
        int end = (int)((start + page.getSize()) > map.size() ? map.size() : (page.getSize() * page.getCurrent()));
        page.setRecords(new ArrayList<>());
        page.setTotal(cids.size());

        if (page.getSize()*(page.getCurrent()-1) <= page.getTotal()) {
            // 分隔列表 当前页存在数据时 设置
            List<String> ids = cids.subList(start, end);
            List<BizWorkLogSummaryVO> voList = ids.stream().map(x->{
                BizWorkLogSummaryVO vo = new BizWorkLogSummaryVO();
                vo.setCreateUser(x);
                List<BizWorkLogSummaryVO.Week> weeks = BeanUtil.copyToList(map.get(x), BizWorkLogSummaryVO.Week.class);
                vo.setWeek(weeks);
                return vo;

            }).collect(Collectors.toList());
            page.setRecords(voList);
        }
        return page;
    }
}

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
package vip.xiaonuo.mes.modular.report.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.BizOrgApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.mestest.entity.MesTest;
import vip.xiaonuo.mes.modular.report.entity.MesReport;
import vip.xiaonuo.mes.modular.report.mapper.MesReportMapper;
import vip.xiaonuo.mes.modular.report.param.MesReportAddParam;
import vip.xiaonuo.mes.modular.report.param.MesReportEditParam;
import vip.xiaonuo.mes.modular.report.param.MesReportIdParam;
import vip.xiaonuo.mes.modular.report.param.MesReportPageParam;
import vip.xiaonuo.mes.modular.report.service.MesReportService;
import vip.xiaonuo.mes.modular.reportparm.entity.MesReportParm;
import vip.xiaonuo.mes.modular.reportparm.service.MesReportParmService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 报表Service接口实现类
 *
 * @author qf
 * @date  2025/03/06 22:03
 **/
@Service
public class MesReportServiceImpl extends ServiceImpl<MesReportMapper, MesReport> implements MesReportService {

    @Resource
    MesReportParmService mesReportParmService;

    @Override
    public Page<MesReport> page(MesReportPageParam mesReportPageParam) {
        QueryWrapper<MesReport> queryWrapper = new QueryWrapper<MesReport>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(mesReportPageParam.getCategoryId())) {
            queryWrapper.lambda().like(MesReport::getCategoryId, mesReportPageParam.getCategoryId());
        }
        if(ObjectUtil.isNotEmpty(mesReportPageParam.getReportName())) {
            queryWrapper.lambda().like(MesReport::getReportName, mesReportPageParam.getReportName());
        }
        if(ObjectUtil.isNotEmpty(mesReportPageParam.getReportCycle())) {
            queryWrapper.lambda().like(MesReport::getReportCycle, mesReportPageParam.getReportCycle());
        }
        if(ObjectUtil.isAllNotEmpty(mesReportPageParam.getSortField(), mesReportPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(mesReportPageParam.getSortOrder());
            queryWrapper.orderBy(true, mesReportPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(mesReportPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MesReport::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(MesReportAddParam mesReportAddParam) {
        MesReport mesReport = BeanUtil.toBean(mesReportAddParam, MesReport.class);
        this.save(mesReport);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(MesReportEditParam mesReportEditParam) {
        MesReport mesReport = this.queryEntity(mesReportEditParam.getId());
        BeanUtil.copyProperties(mesReportEditParam, mesReport);
        this.updateById(mesReport);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<MesReportIdParam> mesReportIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(mesReportIdParamList, MesReportIdParam::getId));
    }

    @Override
    public Map<String, List<Map<String, Object>>> detail(MesReportIdParam mesReportIdParam) {
        Map<String, List<Map<String, Object>>> map = MapUtil.newHashMap();
        MesReport mesReport = this.queryEntity(mesReportIdParam.getId());
        if(ObjectUtil.isNull(mesReport.getReportContent())) return map;

        ObjectMapper mapper = new ObjectMapper();
        try {
            // 直接解析为 List<Map<String, Object>>

            List<Map<String, Object>> result = mapper.readValue(
                    mesReport.getReportContent(), new TypeReference<>() {});
            map.put("report_content",result);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    @Override
    public MesReport queryEntity(String id) {
        MesReport mesReport = this.getById(id);
        if(ObjectUtil.isEmpty(mesReport)) {
            throw new CommonException("报表不存在，id值为：{}", id);
        }
        return mesReport;
    }

    @Override
    public List<MesReport> getListByCategoryId(String CategoryId) {
        return this.list(new QueryWrapper<MesReport>().lambda().eq(MesReport::getCategoryId, CategoryId));
    }

    @Override
    public void updateContent(MesReportEditParam mesReportEditParam) {
        String regex = "#idx\\([^)]*\\)";
        Pattern pattern = Pattern.compile(regex);
        List<MesReportParm> list = new ArrayList<>();
        MesReport mesReport = this.queryEntity(mesReportEditParam.getId());
        mesReport.setReportContent(mesReportEditParam.getReportContent());
        this.updateById(mesReport);

        JSONArray jsonArray = JSONUtil.parseArray(mesReportEditParam.getReportContent());
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            JSONArray dataArray = JSONUtil.parseArray(jsonObject.get("celldata"));
            for (int j = 0; j < dataArray.size(); j++) {
                JSONObject currentObject = dataArray.getJSONObject(j);
                JSONObject vObject = JSONUtil.parseObj(currentObject.get("v").toString());
                if( vObject.containsKey("v") && pattern.matcher(vObject.get("v").toString()).find()){
                    MesReportParm parm = new MesReportParm();
                    parm.setReportId(mesReportEditParam.getId());
                    parm.setParmCode(vObject.get("v").toString());
                    parm.setParmValue("0");
                    list.add(parm);
                }
            }
        }
        mesReportParmService.remove(new QueryWrapper<MesReportParm>().lambda().in(MesReportParm::getReportId, mesReportEditParam.getId()));
        mesReportParmService.saveBatch(list);
    }
}

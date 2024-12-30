/*
Copyright [2020] [https://www.xiaonuo.vip]

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

  http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.

Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：

1.请不要删除和修改根目录下的LICENSE文件。
2.请不要删除和修改Snowy源码头部的版权声明。
3.请保留源码和相关描述文件的项目出处，作者声明等。
4.分发源码时候，请注明软件出处 https://gitee.com/xiaonuobase/snowy
5.在修改包名，模块名称，项目代码等时，请注明软件出处 https://gitee.com/xiaonuobase/snowy
6.若您的项目无法满足以上几点，可申请商业授权，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.jzprocessflow.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.jzprocessflow.entity.JzProcessFlow;
import vip.xiaonuo.biz.modular.jzprocessflow.enums.JzProcessFlowExceptionEnum;
import vip.xiaonuo.biz.modular.jzprocessflow.mapper.JzProcessFlowMapper;
import vip.xiaonuo.biz.modular.jzprocessflow.param.JzProcessFlowParam;
import vip.xiaonuo.biz.modular.jzprocessflow.service.JzProcessFlowService;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.entity.JzProcessFlowDetail;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.service.JzProcessFlowDetailService;
import vip.xiaonuo.biz.modular.jzsheetflow.service.JzSheetFlowService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;


import java.util.List;
import java.util.stream.Collectors;

/**
 * 工艺流程表service接口实现类
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
@Service
public class JzProcessFlowServiceImpl extends ServiceImpl<JzProcessFlowMapper, JzProcessFlow> implements JzProcessFlowService {

    @Resource
    JzProcessFlowDetailService jzProcessFlowDetailService;
    @Resource
    JzSheetFlowService jzSheetFlowService;

    @Override
    public Page<JzProcessFlow> page(JzProcessFlowParam jzProcessFlowParam) {
        QueryWrapper<JzProcessFlow> queryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotNull(jzProcessFlowParam)) {

            // 根据工艺流程名称 查询
            if (ObjectUtil.isNotEmpty(jzProcessFlowParam.getFlowName())) {
                queryWrapper.lambda().like(JzProcessFlow::getFlowName, jzProcessFlowParam.getFlowName());
            }
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<JzProcessFlow> list(JzProcessFlowParam jzProcessFlowParam) {
        return this.list();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(JzProcessFlowParam jzProcessFlowParam) {
        if(this.count(Wrappers.lambdaQuery(JzProcessFlow.class).eq(JzProcessFlow::getFlowName,jzProcessFlowParam.getFlowName())) > 0){
            throw  new CommonException(-2,"工艺流程名称重复");
        }
        String flowId = this.jzSheetFlowService.getBillNum("PJ");
        List<JzProcessFlowDetail> list = jzProcessFlowParam.getProcess().stream().map(x -> {
            JzProcessFlowDetail detail = new JzProcessFlowDetail();
            x.setFlowId(flowId);
            BeanUtil.copyProperties(x, detail);
            return detail;
        }).collect(Collectors.toList());

        JzProcessFlow jzProcessFlow = new JzProcessFlow();
        BeanUtil.copyProperties(jzProcessFlowParam, jzProcessFlow,"cells");
        jzProcessFlow.setCells(JSON.toJSONString(jzProcessFlowParam.getCells()));
        jzProcessFlow.setFlowId(flowId);
        jzProcessFlowDetailService.saveBatch(list);
        this.save(jzProcessFlow);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<JzProcessFlowParam> jzProcessFlowParamList) {
        jzProcessFlowParamList.forEach(jzProcessFlowParam -> {
            this.removeById(jzProcessFlowParam.getId());
        });
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(JzProcessFlowParam jzProcessFlowParam) {

        JzProcessFlow jzProcessFlow = this.queryJzProcessFlow(jzProcessFlowParam);
        //1.删除原有数据，插入新数据
        LambdaQueryWrapper<JzProcessFlowDetail> wrapper = Wrappers.lambdaQuery(JzProcessFlowDetail.class).eq(JzProcessFlowDetail::getFlowId, jzProcessFlow.getFlowId());
        jzProcessFlowDetailService.remove(wrapper);
        List<JzProcessFlowDetail> list = jzProcessFlowParam.getProcess().stream().map(x -> {
            JzProcessFlowDetail detail = new JzProcessFlowDetail();
            x.setFlowId(jzProcessFlow.getFlowId());
            BeanUtil.copyProperties(x, detail);
            return detail;
        }).collect(Collectors.toList());

        BeanUtil.copyProperties(jzProcessFlowParam, jzProcessFlow,"cells","flowId");
        jzProcessFlow.setCells(JSON.toJSONString(jzProcessFlowParam.getCells()));
        jzProcessFlowDetailService.saveBatch(list);
        this.updateById(jzProcessFlow);
    }

    @Override
    public JzProcessFlow detail(JzProcessFlowParam jzProcessFlowParam) {
        return this.queryJzProcessFlow(jzProcessFlowParam);
    }

    /**
     * 获取工艺流程表
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
    private JzProcessFlow queryJzProcessFlow(JzProcessFlowParam jzProcessFlowParam) {
        JzProcessFlow jzProcessFlow = this.getById(jzProcessFlowParam.getId());
        if (ObjectUtil.isNull(jzProcessFlow)) {
            throw new CommonException(JzProcessFlowExceptionEnum.NOT_EXIST.getMessage());
        }
        return jzProcessFlow;
    }

//    @Override
//    public void export(JzProcessFlowParam jzProcessFlowParam) {
//        List<JzProcessFlow> list = this.list(jzProcessFlowParam);
//        PoiUtil.exportExcelWithStream("JzProcessFlow.xlsx", JzProcessFlow.class, list);
//    }

}

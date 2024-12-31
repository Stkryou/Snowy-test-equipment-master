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
package vip.xiaonuo.biz.modular.jzprocess.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.jzprocess.entity.JzProcess;
import vip.xiaonuo.biz.modular.jzprocess.mapper.JzProcessMapper;
import vip.xiaonuo.biz.modular.jzprocess.param.JzProcessParam;
import vip.xiaonuo.biz.modular.jzprocess.service.JzProcessService;
import vip.xiaonuo.biz.modular.jzsheetflow.service.JzSheetFlowService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;

import java.util.List;

/**
 * 工序表service接口实现类
 *
 * @author y.j
 * @date 2023-04-18 11:58:16
 */
@Service
public class JzProcessServiceImpl extends ServiceImpl<JzProcessMapper, JzProcess> implements JzProcessService {

    @Resource
    JzSheetFlowService jzSheetFlowService;

    @Override
    public Page<JzProcess> page(JzProcessParam jzProcessParam) {
        QueryWrapper<JzProcess> queryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotNull(jzProcessParam)) {

            // 根据工序名称 查询
            if (ObjectUtil.isNotEmpty(jzProcessParam.getProcessName())) {
                queryWrapper.lambda().like(JzProcess::getProcessName, jzProcessParam.getProcessName());
            }
            // 根据工序编码 查询
            if (ObjectUtil.isNotEmpty(jzProcessParam.getProcessCode())) {
                queryWrapper.lambda().like(JzProcess::getProcessCode, jzProcessParam.getProcessCode());
            }
            // 根据加工时间(h) 查询
            if (ObjectUtil.isNotEmpty(jzProcessParam.getProcessTime())) {
                queryWrapper.lambda().eq(JzProcess::getProcessTime, jzProcessParam.getProcessTime());
            }
            // 根据工序描述 查询
            if (ObjectUtil.isNotEmpty(jzProcessParam.getProcessDesc())) {
                queryWrapper.lambda().eq(JzProcess::getProcessDesc, jzProcessParam.getProcessDesc());
            }
            // 根据备注 查询
            if (ObjectUtil.isNotEmpty(jzProcessParam.getComment())) {
                queryWrapper.lambda().eq(JzProcess::getComment, jzProcessParam.getComment());
            }
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<JzProcess> list(JzProcessParam jzProcessParam) {
        return this.list();
    }

    @Override
    public void add(JzProcessParam jzProcessParam) {
        JzProcess jzProcess = new JzProcess();

        if(this.count(Wrappers.lambdaQuery(JzProcess.class).eq(JzProcess::getProcessName,jzProcessParam.getProcessName())) > 0){
            throw  new CommonException(-2,"工序名称重复");
        }
        BeanUtil.copyProperties(jzProcessParam, jzProcess);
        jzProcess.setProcessCode(jzSheetFlowService.getBillNum("GX"));
        this.save(jzProcess);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<JzProcessParam> jzProcessParamList) {
        //Integer
        jzProcessParamList.forEach(jzProcessParam -> {
            this.removeById(jzProcessParam.getId());
        });
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(JzProcessParam jzProcessParam) {
        JzProcess jzProcess = this.queryJzProcess(jzProcessParam);
        BeanUtil.copyProperties(jzProcessParam, jzProcess);
        this.updateById(jzProcess);
    }

    @Override
    public JzProcess detail(JzProcessParam jzProcessParam) {
        return this.queryJzProcess(jzProcessParam);
    }

    /**
     * 获取工序表
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */
    private JzProcess queryJzProcess(JzProcessParam jzProcessParam) {
        JzProcess jzProcess = this.getById(jzProcessParam.getId());
        if (ObjectUtil.isNull(jzProcess)) {
            throw new CommonException("工序数据不存在");
        }
        return jzProcess;
    }

//    @Override
//    public void export(JzProcessParam jzProcessParam) {
//        List<JzProcess> list = this.list(jzProcessParam);
//        PoiUtil.exportExcelWithStream("JzProcess.xlsx", JzProcess.class, list);
//    }

}

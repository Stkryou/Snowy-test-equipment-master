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
package vip.xiaonuo.biz.modular.jzprocessflowdetail.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.entity.JzProcessFlowDetail;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.enums.JzProcessFlowDetailExceptionEnum;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.mapper.JzProcessFlowDetailMapper;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.param.JzProcessFlowDetailParam;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.service.JzProcessFlowDetailService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;

import java.util.List;

/**
 * 工艺流程明细表service接口实现类
 *
 * @author y.j
 * @date 2023-05-09 15:54:45
 */
@Service
public class JzProcessFlowDetailServiceImpl extends ServiceImpl<JzProcessFlowDetailMapper, JzProcessFlowDetail> implements JzProcessFlowDetailService {

    @Override
    public Page<JzProcessFlowDetail> page(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        QueryWrapper<JzProcessFlowDetail> queryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotNull(jzProcessFlowDetailParam)) {

            // 根据工艺流程id 查询
            if (ObjectUtil.isNotEmpty(jzProcessFlowDetailParam.getFlowId())) {
                queryWrapper.lambda().eq(JzProcessFlowDetail::getFlowId, jzProcessFlowDetailParam.getFlowId());
            }
            // 根据工序 查询
            if (ObjectUtil.isNotEmpty(jzProcessFlowDetailParam.getProcessCode())) {
                queryWrapper.lambda().eq(JzProcessFlowDetail::getProcessCode, jzProcessFlowDetailParam.getProcessCode());
            }
            // 根据序号 查询
            if (ObjectUtil.isNotEmpty(jzProcessFlowDetailParam.getProcessSort())) {
                queryWrapper.lambda().eq(JzProcessFlowDetail::getProcessSort, jzProcessFlowDetailParam.getProcessSort());
            }
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<JzProcessFlowDetail> list(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        return this.list();
    }

    @Override
    public void add(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        JzProcessFlowDetail jzProcessFlowDetail = new JzProcessFlowDetail();
        BeanUtil.copyProperties(jzProcessFlowDetailParam, jzProcessFlowDetail);
        this.save(jzProcessFlowDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<JzProcessFlowDetailParam> jzProcessFlowDetailParamList) {
        jzProcessFlowDetailParamList.forEach(jzProcessFlowDetailParam -> {
            this.removeById(jzProcessFlowDetailParam.getId());
        });
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        JzProcessFlowDetail jzProcessFlowDetail = this.queryJzProcessFlowDetail(jzProcessFlowDetailParam);
        BeanUtil.copyProperties(jzProcessFlowDetailParam, jzProcessFlowDetail);
        this.updateById(jzProcessFlowDetail);
    }

    @Override
    public JzProcessFlowDetail detail(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        return this.queryJzProcessFlowDetail(jzProcessFlowDetailParam);
    }

    /**
     * 获取工艺流程明细表
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */
    private JzProcessFlowDetail queryJzProcessFlowDetail(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        JzProcessFlowDetail jzProcessFlowDetail = this.getById(jzProcessFlowDetailParam.getId());
        if (ObjectUtil.isNull(jzProcessFlowDetail)) {
            throw new CommonException(JzProcessFlowDetailExceptionEnum.NOT_EXIST.getMessage());
        }
        return jzProcessFlowDetail;
    }

//    @Override
//    public void export(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
//        List<JzProcessFlowDetail> list = this.list(jzProcessFlowDetailParam);
//        PoiUtil.exportExcelWithStream("JzProcessFlowDetail.xlsx", JzProcessFlowDetail.class, list);
//    }

}

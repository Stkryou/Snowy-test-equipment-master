package vip.xiaonuo.biz.modular.jzsheetflow.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.jzsheetflow.entity.JzSheetFlow;
import vip.xiaonuo.biz.modular.jzsheetflow.enums.JzSheetFlowExceptionEnum;
import vip.xiaonuo.biz.modular.jzsheetflow.mapper.JzSheetFlowMapper;
import vip.xiaonuo.biz.modular.jzsheetflow.param.JzSheetFlowParam;
import vip.xiaonuo.biz.modular.jzsheetflow.service.JzSheetFlowService;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;
/**
 * 流水号生成service接口实现类
 *
 * @author y.j
 * @date 2023-06-02 16:02:07
 */
@Service
public class JzSheetFlowServiceImpl extends ServiceImpl<JzSheetFlowMapper, JzSheetFlow> implements JzSheetFlowService {
    @Override
    public Page<JzSheetFlow> page(JzSheetFlowParam jzSheetFlowParam) {
        QueryWrapper<JzSheetFlow> queryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotNull(jzSheetFlowParam)) {
            // 根据 查询
            if (ObjectUtil.isNotEmpty(jzSheetFlowParam.getSheetName())) {
                queryWrapper.lambda().eq(JzSheetFlow::getSheetName, jzSheetFlowParam.getSheetName());
            }
            // 根据 查询
            if (ObjectUtil.isNotEmpty(jzSheetFlowParam.getDateFlow())) {
                queryWrapper.lambda().eq(JzSheetFlow::getDateFlow, jzSheetFlowParam.getDateFlow());
            }
            // 根据 查询
            if (ObjectUtil.isNotEmpty(jzSheetFlowParam.getSerialNumber())) {
                queryWrapper.lambda().eq(JzSheetFlow::getSerialNumber, jzSheetFlowParam.getSerialNumber());
            }
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }
    @Override
    public List<JzSheetFlow> list(JzSheetFlowParam jzSheetFlowParam) {
        return this.list();
    }
    @Override
    public void add(JzSheetFlowParam jzSheetFlowParam) {
        JzSheetFlow jzSheetFlow = new JzSheetFlow();
        BeanUtil.copyProperties(jzSheetFlowParam, jzSheetFlow);
        this.save(jzSheetFlow);
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<JzSheetFlowParam> jzSheetFlowParamList) {
        jzSheetFlowParamList.forEach(jzSheetFlowParam -> {
            this.removeById(jzSheetFlowParam.getId());
        });
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(JzSheetFlowParam jzSheetFlowParam) {
        JzSheetFlow jzSheetFlow = this.queryJzSheetFlow(jzSheetFlowParam);
        BeanUtil.copyProperties(jzSheetFlowParam, jzSheetFlow);
        this.updateById(jzSheetFlow);
    }
    @Override
    public JzSheetFlow detail(JzSheetFlowParam jzSheetFlowParam) {
        return this.queryJzSheetFlow(jzSheetFlowParam);
    }
    /**
     * 获取流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
    private JzSheetFlow queryJzSheetFlow(JzSheetFlowParam jzSheetFlowParam) {
        JzSheetFlow jzSheetFlow = this.getById(jzSheetFlowParam.getId());
        if (ObjectUtil.isNull(jzSheetFlow)) {
            throw new CommonException(JzSheetFlowExceptionEnum.NOT_EXIST.getMessage());
        }
        return jzSheetFlow;
    }
//    @Override
//    public void export(JzSheetFlowParam jzSheetFlowParam) {
//        List<JzSheetFlow> list = this.list(jzSheetFlowParam);
//        PoiUtil.exportExcelWithStream("JzSheetFlow.xlsx", JzSheetFlow.class, list);
//    }

    @Override
    public String getBillNum(String sheetName) {
        return this.baseMapper.getBillNum(sheetName);
    }

    @Override
    public String getNextTaskCode(String sheetName) {
        return  this.baseMapper.getNextTaskCode(sheetName);
    }

}


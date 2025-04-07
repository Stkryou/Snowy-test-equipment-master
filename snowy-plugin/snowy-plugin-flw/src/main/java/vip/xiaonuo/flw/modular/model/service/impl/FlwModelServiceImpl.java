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
package vip.xiaonuo.flw.modular.model.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.ProcessEngineException;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.camunda.bpm.engine.repository.Deployment;
import org.camunda.bpm.engine.repository.DeploymentBuilder;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.camunda.bpm.model.bpmn.Bpmn;
import org.camunda.bpm.model.bpmn.BpmnModelInstance;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.flw.api.FlwParticipateApi;
import vip.xiaonuo.flw.core.listener.FlwGlobalCustomEventListener;
import vip.xiaonuo.flw.core.node.FlwNode;
import vip.xiaonuo.flw.core.parser.ProcessParser;
import vip.xiaonuo.flw.core.ten.FlwTenApi;
import vip.xiaonuo.flw.core.util.NodeUserUtil;
import vip.xiaonuo.flw.modular.model.entity.FlwModel;
import vip.xiaonuo.flw.modular.model.enums.FlwModelClientTypeEnum;
import vip.xiaonuo.flw.modular.model.enums.FlwModelStatusEnum;
import vip.xiaonuo.flw.modular.model.enums.FlwModelWriteDataTableEnum;
import vip.xiaonuo.flw.modular.model.mapper.FlwModelMapper;
import vip.xiaonuo.flw.modular.model.param.*;
import vip.xiaonuo.flw.modular.model.result.*;
import vip.xiaonuo.flw.modular.model.service.FlwModelService;
import vip.xiaonuo.sys.api.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 模型Service接口实现类
 *
 * @author xuyuxiang
 * @date 2022/5/11 15:33
 **/
@Service
public class FlwModelServiceImpl extends ServiceImpl<FlwModelMapper, FlwModel> implements FlwModelService {

    @Resource
    private FlwTenApi flwTenApi;

    @Resource
    private SysOrgApi sysOrgApi;

    @Resource
    private SysPositionApi sysPositionApi;

    @Resource
    private SysRoleApi sysRoleApi;

    @Resource
    private SysUserApi sysUserApi;

    @Resource
    private RepositoryService repositoryService;

    @Resource
    private SysGroupApi sysGroupApi;

    @Override
    public Page<FlwModel> page(FlwModelPageParam flwModelPageParam) {
        QueryWrapper<FlwModel> queryWrapper = new QueryWrapper<FlwModel>().checkSqlInjection();
        // 构建基础查询条件
        buildBasicQueryCondition(queryWrapper.lambda(),
                flwModelPageParam.getCategory(),
                flwModelPageParam.getSearchKey(),
                flwModelPageParam.getModelStatus());

        // 处理排序
        handleSorting(queryWrapper, flwModelPageParam.getSortField(), flwModelPageParam.getSortOrder());

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<FlwModel> allList(FlwModelListParam flwModelListParam) {
        LambdaQueryWrapper<FlwModel> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        // 构建基础查询条件
        buildBasicQueryCondition(lambdaQueryWrapper,
                flwModelListParam.getCategory(),
                flwModelListParam.getSearchKey(),
                flwModelListParam.getModelStatus());

        return this.list(lambdaQueryWrapper);
    }

    @Override
    public List<FlwModel> myList(FlwModelMyParam flwModelMyParam) {
        LambdaQueryWrapper<FlwModel> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        // 构建基础查询条件
        buildBasicQueryCondition(lambdaQueryWrapper,
                flwModelMyParam.getCategory(),
                flwModelMyParam.getSearchKey(),
                // 只查询已启用的
                FlwModelStatusEnum.ENABLE.getValue());

        // 如果为空默认是PC端
        String clientType = ObjectUtil.defaultIfEmpty(flwModelMyParam.getClientType(),
                FlwModelClientTypeEnum.PC.getValue());

        // 筛选当前用户可发起的
        return this.filterMyModel(this.list(lambdaQueryWrapper), clientType);
    }

    /**
     * 构建基础查询条件
     *
     * @param queryWrapper 查询条件构造器
     * @param category 分类
     * @param searchKey 搜索关键词
     * @param modelStatus 模型状态
     */
    private void buildBasicQueryCondition(LambdaQueryWrapper<FlwModel> queryWrapper,
                                          String category,
                                          String searchKey,
                                          String modelStatus) {
        if(ObjectUtil.isNotEmpty(category)) {
            queryWrapper.eq(FlwModel::getCategory, category);
        }
        if(ObjectUtil.isNotEmpty(searchKey)) {
            queryWrapper.like(FlwModel::getName, searchKey);
        }
        if(ObjectUtil.isNotEmpty(modelStatus)) {
            queryWrapper.eq(FlwModel::getModelStatus, modelStatus);
        }
        queryWrapper.orderByAsc(FlwModel::getSortCode);
    }

    /**
     * 处理排序
     *
     * @param queryWrapper 查询条件构造器
     * @param sortField 排序字段
     * @param sortOrder 排序方式
     */
    private void handleSorting(QueryWrapper<FlwModel> queryWrapper, String sortField, String sortOrder) {
        if(ObjectUtil.isAllNotEmpty(sortField, sortOrder)) {
            CommonSortOrderEnum.validate(sortOrder);
            queryWrapper.orderBy(true, sortOrder.equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(sortField));
        } else {
            queryWrapper.lambda().orderByAsc(FlwModel::getSortCode);
        }
    }

    /**
     * 筛选当前用户的模型
     *
     * @param list 模型列表
     * @param clientType 客户端类型
     * @return 过滤后的模型列表
     */
    private List<FlwModel> filterMyModel(List<FlwModel> list, String clientType) {
        String loginId = StpUtil.getLoginIdAsString();
        String clientTypeUpperCase = ObjectUtil.isNotEmpty(clientType) ? clientType.toUpperCase() : null;

        return list.stream()
                .filter(flwModel -> {
                    String processJson = flwModel.getProcessJson();
                    if(ObjectUtil.isEmpty(processJson)) {
                        return false;
                    }

                    FlwNode flwNode = JSONUtil.toBean(processJson, FlwNode.class);
                    FlwNode.FlwNodeProperties properties = flwNode.getProperties();
                    FlwNode.FlwNodeConfigProp configInfo = properties.getConfigInfo();

                    // 客户端类型显示限制检查
                    if(clientTypeUpperCase != null) {
                        // PC端检查
                        if(clientTypeUpperCase.equals(FlwModelClientTypeEnum.PC.getValue())
                                && Boolean.TRUE.equals(configInfo.getProcessHidePcIcon())) {
                            return false;
                        }
                        // 移动端检查
                        if(clientTypeUpperCase.equals(FlwModelClientTypeEnum.MOBILE.getValue())
                                && Boolean.TRUE.equals(configInfo.getProcessHideMobileIcon())) {
                            return false;
                        }
                    }

                    // 参与权限检查
                    List<FlwNode.FlwNodeParticipateProp> participateInfo = properties.getParticipateInfo();
                    if(ObjectUtil.isEmpty(participateInfo)) {
                        return true;
                    }

                    // 处理参与者信息
                    List<String> processParticipateInfo = NodeUserUtil.handleProcessParticipateInfo(
                            JSONUtil.toJsonStr(participateInfo));
                    return ObjectUtil.isEmpty(processParticipateInfo) ||
                            processParticipateInfo.contains(loginId);
                })
                .collect(Collectors.toList());
    }

    @Override
    public Page<FlwModel> userModelSelector(String category, String searchKey) {
        LambdaQueryWrapper<FlwModel> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        // 构建基础查询条件
        buildBasicQueryCondition(lambdaQueryWrapper, category, searchKey, FlwModelStatusEnum.ENABLE.getValue());

        Page<FlwModel> page = this.page(CommonPageRequest.defaultPage(), lambdaQueryWrapper);
        page.setRecords(this.filterMyModel(page.getRecords(), null));
        return page;
    }

    @Override
    public void add(FlwModelAddParam flwModelAddParam) {
        FlwModel flwModel = BeanUtil.toBean(flwModelAddParam, FlwModel.class);
        // 设置默认值
        if(ObjectUtil.isEmpty(flwModel.getWriteDataTable())) {
            flwModel.setWriteDataTable(FlwModelWriteDataTableEnum.YES.getValue());
        }
        // 随机生成编码
        flwModel.setCode(RandomUtil.randomString(10));
        // 默认禁用
        flwModel.setModelStatus(FlwModelStatusEnum.DISABLED.getValue());
        this.save(flwModel);
    }

    @Override
    public void edit(FlwModelEditParam flwModelEditParam) {
        FlwModel flwModel = this.queryEntity(flwModelEditParam.getId());

        // 校验不可更改的属性
        validateImmutableProperties(flwModel, flwModelEditParam);

        // 复制属性
        BeanUtil.copyProperties(flwModelEditParam, flwModel);
        this.updateById(flwModel);
    }

    /**
     * 校验不可更改的属性
     *
     * @param flwModel 原模型对象
     * @param flwModelEditParam 编辑参数
     */
    private void validateImmutableProperties(FlwModel flwModel, FlwModelEditParam flwModelEditParam) {
        // 不可更改表单类型
        if(ObjectUtil.isAllNotEmpty(flwModelEditParam.getFormType(), flwModel.getFormType())
                && !flwModel.getFormType().equals(flwModelEditParam.getFormType())) {
            throw new CommonException("不可更改表单类型，模型id为：{}", flwModel.getId());
        }

        // 不可更改是否落库
        if(ObjectUtil.isAllNotEmpty(flwModelEditParam.getWriteDataTable(), flwModel.getWriteDataTable())
                && !flwModel.getWriteDataTable().equals(flwModelEditParam.getWriteDataTable())) {
            throw new CommonException("不可更改是否写入数据表，模型id为：{}", flwModel.getId());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<FlwModelIdParam> flwModelIdParamList) {
        List<String> modelIdList = flwModelIdParamList.stream()
                .map(FlwModelIdParam::getId)
                .collect(Collectors.toList());

        if(ObjectUtil.isNotEmpty(modelIdList)) {
            // 删除关联的流程定义
            deleteRelatedProcessDefinitions(modelIdList);

            // 删除模型
            this.removeBatchByIds(modelIdList);
        }
    }

    /**
     * 删除关联的流程定义
     *
     * @param modelIdList 模型ID列表
     */
    private void deleteRelatedProcessDefinitions(List<String> modelIdList) {
        List<FlwModel> flwModelList = this.listByIds(modelIdList);
        flwModelList.forEach(flwModel -> {
            String processJson = flwModel.getProcessJson();
            if(ObjectUtil.isNotEmpty(processJson)) {
                // 查询流程定义并删除
                repositoryService.createProcessDefinitionQuery()
                        .processDefinitionKey(JSONUtil.parseObj(processJson).getStr("id"))
                        .list()
                        .forEach(processDefinition ->
                                repositoryService.deleteDeployment(
                                        processDefinition.getDeploymentId(), true));
            }
        });
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deploy(@NotNull FlwModelIdParam flwModelIdParam) {
        try {
            FlwModel flwModel = this.queryEntity(flwModelIdParam.getId());

            // 验证模型是否已完成设计
            String processJson = flwModel.getProcessJson();
            if(ObjectUtil.isEmpty(processJson)) {
                throw new CommonException("请先完成模型设计，名称为：{}", flwModel.getName());
            }

            // 构建并部署BPMN模型
            Deployment deployment = buildAndDeployBpmnModel(flwModel, processJson);

            // 更新模型部署信息
            updateModelDeploymentInfo(flwModel, deployment);

        } catch (ProcessEngineException e) {
            throw new CommonException("模型部署异常，id值为：{}，原因为：{}",
                    flwModelIdParam.getId(), ExceptionUtil.getMessage(e));
        }
    }

    /**
     * 构建并部署BPMN模型
     *
     * @param flwModel 流程模型
     * @param processJson 流程JSON
     * @return 部署对象
     */
    private Deployment buildAndDeployBpmnModel(FlwModel flwModel, String processJson) {
        // 构建BPMN模型
        FlwNode process = JSONUtil.toBean(processJson, FlwNode.class);
        process.setTitle(flwModel.getName());
        BpmnModelInstance bpmnModelInstance = ProcessParser.buildBpmnModelInstance(JSONUtil.toJsonStr(process));
        String flowXml = Bpmn.convertToString(bpmnModelInstance);

        // 构建部署
        DeploymentBuilder deploymentBuilder = repositoryService.createDeployment()
                .addString(flwModel.getName() + ".bpmn", flowXml)
                .name(flwModel.getName());

        // 添加租户ID
        if(flwTenApi.getTenEnabled()) {
            deploymentBuilder.tenantId(flwTenApi.getCurrentTenId());
        }

        // 执行部署
        return deploymentBuilder.deploy();
    }

    /**
     * 更新模型部署信息
     *
     * @param flwModel 流程模型
     * @param deployment 部署对象
     */
    private void updateModelDeploymentInfo(FlwModel flwModel, Deployment deployment) {
        // 查询流程定义
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
                .deploymentId(deployment.getId())
                .singleResult();

        // 更新模型信息
        flwModel.setDefinitionId(processDefinition.getId());
        flwModel.setDeploymentId(processDefinition.getDeploymentId());
        flwModel.setVersionCode(StrUtil.format("V{}.0", processDefinition.getVersion()));
        flwModel.setProcessXml(Bpmn.convertToString(
                repositoryService.getBpmnModelInstance(processDefinition.getId())));

        this.updateById(flwModel);
    }

    @Override
    public FlwModel detail(FlwModelIdParam flwModelIdParam) {
        return this.queryEntity(flwModelIdParam.getId());
    }

    @Override
    public FlwModel queryEntity(String id) {
        FlwModel flwModel = this.getById(id);
        if(ObjectUtil.isEmpty(flwModel)) {
            throw new CommonException("模型不存在，id值为：{}", id);
        }

        // 增加字段后兼容已有数据，设置默认值
        if (ObjectUtil.isEmpty(flwModel.getWriteDataTable())) {
            flwModel.setWriteDataTable(FlwModelWriteDataTableEnum.YES.getValue());
        }
        return flwModel;
    }

    @Override
    public FlwModel queryEntityByDefinitionId(String processDefinitionId) {
        FlwModel flwModel = this.getOne(new LambdaQueryWrapper<FlwModel>()
                .eq(FlwModel::getDefinitionId, processDefinitionId));

        if(ObjectUtil.isEmpty(flwModel)) {
            throw new CommonException("模型不存在，流程定义id值为：{}", processDefinitionId);
        }
        return flwModel;
    }

    @Override
    public void disableModel(FlwModelIdParam flwModelIdParam) {
        updateModelStatus(flwModelIdParam.getId(), FlwModelStatusEnum.DISABLED.getValue());
    }

    @Override
    public void enableModel(FlwModelIdParam flwModelIdParam) {
        updateModelStatus(flwModelIdParam.getId(), FlwModelStatusEnum.ENABLE.getValue());
    }

    /**
     * 更新模型状态
     *
     * @param modelId 模型ID
     * @param status 状态值
     */
    private void updateModelStatus(String modelId, String status) {
        this.update(new LambdaUpdateWrapper<FlwModel>()
                .eq(FlwModel::getId, modelId)
                .set(FlwModel::getModelStatus, status));
    }

    @Override
    public void downVersion(FlwModelIdParam flwModelIdParam) {
        FlwModel flwModel = this.queryEntity(flwModelIdParam.getId());

        // 验证流程定义是否存在
        String definitionId = flwModel.getDefinitionId();
        String deploymentId = flwModel.getDeploymentId();
        validateProcessDefinition(flwModel, definitionId, deploymentId);

        // 获取当前流程定义
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
                .processDefinitionId(definitionId)
                .singleResult();
        validateVersionDowngradable(flwModel, processDefinition);

        // 查找上一个版本并更新模型
        updateToPreviousVersion(flwModel, processDefinition);
    }

    /**
     * 验证流程定义是否存在
     */
    private void validateProcessDefinition(FlwModel flwModel, String definitionId, String deploymentId) {
        if(ObjectUtil.hasEmpty(definitionId, deploymentId)) {
            throw new CommonException("请先完成模型设计，名称为：{}", flwModel.getName());
        }
    }

    /**
     * 验证版本是否可以降级
     */
    private void validateVersionDowngradable(FlwModel flwModel, ProcessDefinition processDefinition) {
        if(ObjectUtil.isEmpty(processDefinition)) {
            throw new CommonException("模型的流程定义不存在，id值为：{}", flwModel.getId());
        }

        if(processDefinition.getVersion() == 1) {
            throw new CommonException("当前模型无历史版本，id值为：{}", flwModel.getId());
        }
    }

    /**
     * 更新到上一个版本
     */
    private void updateToPreviousVersion(FlwModel flwModel, ProcessDefinition processDefinition) {
        // 查找上一个版本
        ProcessDefinition previousVersion = repositoryService.createProcessDefinitionQuery()
                .processDefinitionKey(processDefinition.getKey())
                .processDefinitionVersion(processDefinition.getVersion() - 1)
                .singleResult();

        if(ObjectUtil.isEmpty(previousVersion)) {
            throw new CommonException("当前模型上一版本流程定义数据不存在，id值为：{}", flwModel.getId());
        }

        Deployment deployment = repositoryService.createDeploymentQuery()
                .deploymentId(previousVersion.getDeploymentId())
                .singleResult();

        if(ObjectUtil.isEmpty(deployment)) {
            throw new CommonException("当前模型上一版本流程部署数据不存在，id值为：{}", flwModel.getId());
        }

        // 更新模型信息
        flwModel.setDefinitionId(previousVersion.getId());
        flwModel.setDeploymentId(previousVersion.getDeploymentId());
        flwModel.setVersionCode(StrUtil.format("V{}.0", previousVersion.getVersion()));
        flwModel.setProcessXml(Bpmn.convertToString(
                repositoryService.getBpmnModelInstance(previousVersion.getId())));

        this.updateById(flwModel);
    }

    @Override
    public List<Tree<String>> orgTreeSelector() {
        return sysOrgApi.orgTreeSelector();
    }

    @SuppressWarnings("ALL")
    @Override
    public Page<FlwModelOrgResult> orgListSelector(FlwModelSelectorOrgListParam flwModelSelectorOrgListParam) {
        return BeanUtil.toBean(sysOrgApi.orgListSelector(flwModelSelectorOrgListParam.getParentId()), Page.class);
    }

    @SuppressWarnings("ALL")
    @Override
    public Page<FlwModelPositionResult> positionSelector(FlwModelSelectorPositionParam flwModelSelectorPositionParam) {
        return BeanUtil.toBean(sysPositionApi.positionSelector(
                flwModelSelectorPositionParam.getOrgId(),
                flwModelSelectorPositionParam.getSearchKey()), Page.class);
    }

    @SuppressWarnings("ALL")
    @Override
    public Page<FlwModelRoleResult> roleSelector(FlwModelSelectorRoleParam flwModelSelectorRoleParam) {
        return BeanUtil.toBean(sysRoleApi.roleSelector(
                flwModelSelectorRoleParam.getOrgId(),
                flwModelSelectorRoleParam.getCategory(),
                flwModelSelectorRoleParam.getSearchKey(),
                null, false), Page.class);
    }

    @SuppressWarnings("ALL")
    @Override
    public Page<FlwModelUserResult> userSelector(FlwModelSelectorUserParam flwModelSelectorUserParam) {
        return BeanUtil.toBean(sysUserApi.userSelector(
                flwModelSelectorUserParam.getOrgId(),
                flwModelSelectorUserParam.getSearchKey()), Page.class);
    }

    @Override
    public List<String> executionListenerSelector() {
        return getBeanClassNames(SpringUtil.getBeansOfType(ExecutionListener.class).values());
    }

    @Override
    public List<String> executionListenerSelectorForCustomEvent() {
        return getBeanClassNames(SpringUtil.getBeansOfType(FlwGlobalCustomEventListener.class).values());
    }

    @Override
    public List<String> taskListenerSelector() {
        return getBeanClassNames(SpringUtil.getBeansOfType(TaskListener.class).values());
    }

    /**
     * 获取Bean的类名列表
     *
     * @param collection Bean集合
     * @return 类名列表
     */
    private <T> List<String> getBeanClassNames(Collection<T> collection) {
        if (ObjectUtil.isNotEmpty(collection)) {
            return collection.stream()
                    .map(bean -> bean.getClass().getName())
                    .collect(Collectors.toList());
        }
        return CollectionUtil.newArrayList();
    }

    @Override
    public FlwModel validModel(String modelId) {
        FlwModel flwModel = this.queryEntity(modelId);

        // 验证模型数据完整性
        if(ObjectUtil.hasEmpty(flwModel.getProcessJson(), flwModel.getProcessXml(),
                flwModel.getDefinitionId(), flwModel.getDeploymentId())) {
            throw new CommonException("模型数据错误，名称为：{}", flwModel.getName());
        }

        // 验证模型状态
        if (flwModel.getModelStatus().equals(FlwModelStatusEnum.DISABLED.getValue())) {
            throw new CommonException("模型未启用，名称为：{}", flwModel.getName());
        }

        return flwModel;
    }

    @Override
    public Page<FlwModel> modelSelector(FlwModelSelectorParam flwModelSelectorParam) {
        QueryWrapper<FlwModel> queryWrapper = new QueryWrapper<FlwModel>().checkSqlInjection();

        // 添加查询条件
        if(ObjectUtil.isNotEmpty(flwModelSelectorParam.getCategory())) {
            queryWrapper.lambda().eq(FlwModel::getCategory, flwModelSelectorParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(flwModelSelectorParam.getSearchKey())) {
            queryWrapper.lambda().like(FlwModel::getName, flwModelSelectorParam.getSearchKey());
        }
        if(ObjectUtil.isNotEmpty(flwModelSelectorParam.getProcessModelId())) {
            queryWrapper.lambda().ne(FlwModel::getId, flwModelSelectorParam.getProcessModelId());
        }

        // 只查询部分字段和已启用的模型
        queryWrapper.lambda()
                .select(FlwModel::getId, FlwModel::getName, FlwModel::getIcon,
                        FlwModel::getColor, FlwModel::getIconMobile)
                .eq(FlwModel::getModelStatus, FlwModelStatusEnum.ENABLE.getValue())
                .orderByAsc(FlwModel::getSortCode);

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<FlwModel> detailByIdList(FlwModelIdListParam flwModelIdListParam) {
        return this.list(new LambdaQueryWrapper<FlwModel>()
                // 只查询部分字段
                .select(FlwModel::getId, FlwModel::getName, FlwModel::getIcon,
                        FlwModel::getColor, FlwModel::getIconMobile)
                .in(FlwModel::getId, flwModelIdListParam.getIdList())
                .orderByDesc(FlwModel::getSortCode));
    }

    @Override
    public List<String> participateProviderSelectorForCustom() {
        return getBeanClassNames(SpringUtil.getBeansOfType(FlwParticipateApi.class).values());
    }

    @SuppressWarnings("ALL")
    @Override
    public Page<FlwModelGroupResult> groupSelector(FlwModelSelectorGroupParam flwModelSelectorGroupParam) {
        // 设置默认分页参数
        int current = ObjectUtil.defaultIfNull(flwModelSelectorGroupParam.getCurrent(), 0);
        int size = ObjectUtil.defaultIfNull(flwModelSelectorGroupParam.getSize(), 10);

        return BeanUtil.toBean(sysGroupApi.groupSelector(
                flwModelSelectorGroupParam.getSearchKey(),
                current, size), Page.class);
    }
}
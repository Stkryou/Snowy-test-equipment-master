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
package vip.xiaonuo.mes.modular.mestest.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.mestest.entity.MesTest;
import vip.xiaonuo.mes.modular.mestest.mapper.MesTestMapper;
import vip.xiaonuo.mes.modular.mestest.param.MesTestAddParam;
import vip.xiaonuo.mes.modular.mestest.param.MesTestEditParam;
import vip.xiaonuo.mes.modular.mestest.param.MesTestIdParam;
import vip.xiaonuo.mes.modular.mestest.param.MesTestPageParam;
import vip.xiaonuo.mes.modular.mestest.service.MesTestService;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * MES测试表Service接口实现类
 *
 * @author yong
 * @date 2025/03/04 15:12
 **/
@Service
public class MesTestServiceImpl extends ServiceImpl<MesTestMapper, MesTest> implements MesTestService {


    @Override
    public Page<MesTest> page(MesTestPageParam mesTestPageParam) {
        QueryWrapper<MesTest> queryWrapper = new QueryWrapper<MesTest>().checkSqlInjection();
        if (ObjectUtil.isAllNotEmpty(mesTestPageParam.getSortField(), mesTestPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(mesTestPageParam.getSortOrder());
            queryWrapper.orderBy(true, mesTestPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(mesTestPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MesTest::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(List<Map<String,Object>> mesTestAddParam) {
        List<MesTest> collect = mesTestAddParam.stream().map(x -> {
            MesTest mesTest = new MesTest();
            mesTest.setFile(x.toString());
            return mesTest;
        }).collect(Collectors.toList());
        this.saveBatch(collect);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(MesTestEditParam mesTestEditParam) {
        MesTest mesTest = this.queryEntity(mesTestEditParam.getId());
        BeanUtil.copyProperties(mesTestEditParam, mesTest);
        this.updateById(mesTest);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<MesTestIdParam> mesTestIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(mesTestIdParamList, MesTestIdParam::getId));
    }

    @Override
    public Map<String, Object> detail(MesTestIdParam mesTestIdParam) {
        MesTest mesTest = this.queryEntity(mesTestIdParam.getId());
        Map<String, Object> value = BeanUtil.beanToMap(mesTest);
        String content = mesTest.getFile();

//        // 替换键值对中的 = 为 :
//        content = content.replaceAll("([a-zA-Z_]+)=", "\"$1\": ");
//
//        // 给字符串值添加引号（排除null和数字）
//        content = content.replaceAll(": ([a-zA-Z_][a-zA-Z0-9_]*)", ": \"$1\"");
//
//        // 处理数组中的null值和结构
//        content = content.replaceAll("\\[null", "[null")
//                .replaceAll("null", "null")
//                .replaceAll("\\], \\[", "], [");
//
//        // 处理空数组的语法
//        content = content.replaceAll("=\\[\\]", ": []");
//
//        // 包裹整个内容为JSON对象
//        if (!content.startsWith("{")) {
//            content = "{" + content + "}";
//        }
////        List<String> list = JSONUtil.toList(file, String.class);
        List<String> file1 = List.of(content);
        value.put("file", file1);
        return value;
    }

    @Override
    public MesTest queryEntity(String id) {
        MesTest mesTest = this.getById(id);
        if (ObjectUtil.isEmpty(mesTest)) {
            throw new CommonException("MES测试表不存在，id值为：{}", id);
        }
        return mesTest;
    }

}

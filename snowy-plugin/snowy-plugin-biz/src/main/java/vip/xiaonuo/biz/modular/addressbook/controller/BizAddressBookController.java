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
package vip.xiaonuo.biz.modular.addressbook.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.addressbook.entity.BizAddressBook;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookAddParam;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookEditParam;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookIdParam;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookPageParam;
import vip.xiaonuo.biz.modular.addressbook.service.BizAddressBookService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 外部通讯录控制器
 *
 * @author wsx
 * @date  2025/02/12 16:48
 */
@Tag(name = "外部通讯录控制器")
@RestController
@Validated
public class BizAddressBookController {

    @Resource
    private BizAddressBookService bizAddressBookService;

    /**
     * 获取外部通讯录分页
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    @Operation(summary = "获取外部通讯录分页")
    @SaCheckPermission("/biz/addressbook/page")
    @GetMapping("/biz/addressbook/page")
    public CommonResult<Page<BizAddressBook>> page(BizAddressBookPageParam bizAddressBookPageParam) {
        return CommonResult.data(bizAddressBookService.page(bizAddressBookPageParam));
    }

    /**
     * 添加外部通讯录
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    @Operation(summary = "添加外部通讯录")
    @CommonLog("添加外部通讯录")
    @SaCheckPermission("/biz/addressbook/add")
    @PostMapping("/biz/addressbook/add")
    public CommonResult<String> add(@RequestBody @Valid BizAddressBookAddParam bizAddressBookAddParam) {
        bizAddressBookService.add(bizAddressBookAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑外部通讯录
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    @Operation(summary = "编辑外部通讯录")
    @CommonLog("编辑外部通讯录")
    @SaCheckPermission("/biz/addressbook/edit")
    @PostMapping("/biz/addressbook/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizAddressBookEditParam bizAddressBookEditParam) {
        bizAddressBookService.edit(bizAddressBookEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除外部通讯录
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    @Operation(summary = "删除外部通讯录")
    @CommonLog("删除外部通讯录")
    @SaCheckPermission("/biz/addressbook/delete")
    @PostMapping("/biz/addressbook/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizAddressBookIdParam> bizAddressBookIdParamList) {
        bizAddressBookService.delete(bizAddressBookIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取外部通讯录详情
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    @Operation(summary = "获取外部通讯录详情")
    @SaCheckPermission("/biz/addressbook/detail")
    @GetMapping("/biz/addressbook/detail")
    public CommonResult<BizAddressBook> detail(@Valid BizAddressBookIdParam bizAddressBookIdParam) {
        return CommonResult.data(bizAddressBookService.detail(bizAddressBookIdParam));
    }

}

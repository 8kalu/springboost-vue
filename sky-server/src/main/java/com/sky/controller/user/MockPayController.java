package com.sky.controller.user;

import com.sky.result.Result;
import com.sky.service.OrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 模拟支付（开发/测试用）
 * 由于未申请微信支付，通过此接口模拟支付成功回调
 */
@RestController("userMockPayController")
@RequestMapping("/user/order")
@Slf4j
@Api(tags = "模拟支付接口（开发测试用）")
public class MockPayController {

    @Autowired
    private OrderService orderService;

    /**
     * 模拟支付成功
     * 传入订单号，直接修改订单状态为"已支付→待接单"
     *
     * @param orderNumber 订单号
     * @return
     */
    @PutMapping("/mockPaySuccess")
    @ApiOperation("模拟支付成功")
    public Result mockPaySuccess(@RequestParam String orderNumber) {
        log.info("模拟支付成功，订单号：{}", orderNumber);
        orderService.paySuccess(orderNumber);
        log.info("订单 {} 支付成功，状态已更新为待接单", orderNumber);
        return Result.success();
    }
}

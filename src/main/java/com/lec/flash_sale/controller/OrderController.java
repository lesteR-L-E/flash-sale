package com.lec.flash_sale.controller;

import com.lec.flash_sale.common.Result;
import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.dto.ProductCreateDTO;
import com.lec.flash_sale.entity.Product;
import com.lec.flash_sale.entity.User;
import com.lec.flash_sale.service.OrderService;
import com.lec.flash_sale.service.ProductService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/list")
    public Result getBoughtList(HttpSession session) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return Result.fail(ResultCode.UNAUTHORIZED);
        }

        return Result.success(orderService.getBoughtList(user.getId()));
    }

    // 支付
    @PostMapping("/pay/{id}")
    public Result pay(@PathVariable Long id) {
        orderService.payOrder(id);
        return Result.success();
    }

    // 取消（退款）
    @PostMapping("/cancel/{id}")
    public Result cancel(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return Result.success();
    }
}

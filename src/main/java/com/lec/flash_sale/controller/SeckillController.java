package com.lec.flash_sale.controller;

import com.lec.flash_sale.common.Result;
import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.dto.SeckillResultDTO;
import com.lec.flash_sale.entity.User;
import com.lec.flash_sale.service.SeckillService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/seckill")
public class SeckillController {

    @Autowired
    private SeckillService seckillService;

    @PostMapping("/{productId}")
    public Result seckill(@PathVariable Long productId,
                          HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return Result.fail(ResultCode.UNAUTHORIZED);
        }

        SeckillResultDTO dto = seckillService.doSeckill(user.getId(), productId);
        return Result.success(dto);
    }
}

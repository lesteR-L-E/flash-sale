package com.lec.flash_sale.controller;

import com.lec.flash_sale.common.Result;
import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.dto.SendCodeRequestDTO;
import com.lec.flash_sale.dto.UserLoginDTO;
import com.lec.flash_sale.dto.UserRegisterDTO;
import com.lec.flash_sale.entity.User;
import com.lec.flash_sale.service.RiskControlService;
import com.lec.flash_sale.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private RiskControlService riskControlService;

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody UserRegisterDTO dto) {
        userService.register(dto);
        return Result.success(null);
    }

    @PostMapping("/login")
    public Result<User> login(@Valid @RequestBody UserLoginDTO dto, HttpSession session) {
        if ((dto.getUsername() == null || dto.getUsername().isEmpty()) &&
                (dto.getPhone() == null || dto.getPhone().isEmpty()) &&
                (dto.getEmail() == null || dto.getEmail().isEmpty())) {

            return Result.fail(ResultCode.LOGIN_TYPE_NOT_SELECTED);
        }

        User user = userService.login(dto);

        session.setAttribute("user", user);

        return Result.success(user);
    }

    @PostMapping("/sendCode")
    public Result<?> sendCode(@RequestBody SendCodeRequestDTO request, HttpServletRequest httpRequest) {
        String ip = httpRequest.getRemoteAddr();

        userService.sendCode(request.getPhone(), request.getEmail(), ip);

        return Result.success("验证码已发送");
    }
}

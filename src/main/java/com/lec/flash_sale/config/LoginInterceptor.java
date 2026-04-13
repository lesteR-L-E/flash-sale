package com.lec.flash_sale.config;

import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.entity.User;
import com.lec.flash_sale.exception.BusinessException;
import com.lec.flash_sale.mapper.UserMapper;
import com.lec.flash_sale.service.RiskControlService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Autowired
    private RiskControlService riskControlService;

    @Override
    public boolean preHandle (HttpServletRequest request,
                              HttpServletResponse response,
                              Object handler) throws Exception {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        User user = (User) session.getAttribute("user");
        Long userId = user.getId();

        if (riskControlService.isHighRisk(userId)) {
            session.invalidate();
            throw new BusinessException(ResultCode.USER_HIGH_RISK);
        }

        return true;
    }

}

package com.lec.flash_sale.service;

import com.lec.flash_sale.dto.UserLoginDTO;
import com.lec.flash_sale.dto.UserRegisterDTO;
import com.lec.flash_sale.entity.User;

public interface UserService {

    void register(UserRegisterDTO dto);

    User login(UserLoginDTO dto);

    void sendCode(String phone, String email, String ip);
}
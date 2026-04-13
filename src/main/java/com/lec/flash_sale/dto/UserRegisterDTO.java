package com.lec.flash_sale.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegisterDTO {

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6,max = 20,message = "密码长度必须在6-20之间")
    private String password;

    @Email(message = "请输入正确的Email格式")
    private String email;

    private String phone;

    @NotBlank(message = "验证码不能为空")
    private String code;

}

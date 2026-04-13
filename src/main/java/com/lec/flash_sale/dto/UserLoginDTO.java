package com.lec.flash_sale.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

public class UserLoginDTO {
    @Getter
    @Setter
    private String username;

    @Getter
    @Setter
    private String phone;

    @Getter
    @Setter
    private String email;

    @Getter
    @Setter
    @NotBlank(message = "密码不能为空")
    private String password;
}

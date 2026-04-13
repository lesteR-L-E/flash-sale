package com.lec.flash_sale.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {

    private Long id;

    private String username;

    private String password;

    private String phone;

    private String email;

    private LocalDateTime createTime;
}
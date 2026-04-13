package com.lec.flash_sale.dto;

import lombok.Data;

@Data
public class SendCodeRequestDTO {
    private String phone;
    private String email;
}

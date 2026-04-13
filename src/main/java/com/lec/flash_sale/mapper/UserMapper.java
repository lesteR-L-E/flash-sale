package com.lec.flash_sale.mapper;

import com.lec.flash_sale.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    User selectByUsername(@Param("username") String username);

    User selectByPhone(@Param("phone") String phone);

    User selectByEmail(@Param("email") String email);

    User selectByID(@Param("id")Integer id);

    int insert(User user);
}
package com.lec.flash_sale.service.impl;

import com.lec.flash_sale.common.ResultCode;
import com.lec.flash_sale.dto.UserLoginDTO;
import com.lec.flash_sale.dto.UserRegisterDTO;
import com.lec.flash_sale.entity.User;
import com.lec.flash_sale.exception.BusinessException;
import com.lec.flash_sale.mapper.UserMapper;
import com.lec.flash_sale.service.UserService;
import com.lec.flash_sale.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void register (UserRegisterDTO dto) {

        // 1. 基础校验
        String key = getString(dto);

        String cacheCode = redisTemplate.opsForValue().get(key);

        if (cacheCode == null) {
            throw new BusinessException(ResultCode.CODE_OUTDATE);
        }

        if (!cacheCode.equals(dto.getCode())) {
            throw new BusinessException(ResultCode.CODE_ERROR);
        }

        // 4. ✅ 验证通过后立即删除（防复用）
        redisTemplate.delete(key);

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());

        String encodedPassword = PasswordUtil.encode(dto.getPassword());
        user.setPassword(encodedPassword);

        userMapper.insert(user);
    }

    private static String getString(UserRegisterDTO dto) {
        if ((dto.getPhone() == null || dto.getPhone().isEmpty()) &&
                (dto.getEmail() == null || dto.getEmail().isEmpty())) {
            throw new BusinessException(ResultCode.REGISTER_TYPE_NOT_SELECTED);
        }

        if (dto.getCode() == null || dto.getCode().isEmpty()) {
            throw new BusinessException(ResultCode.CODE_EMPTY);
        }

        // 2. 确定目标（手机号 or 邮箱）
        String target = (dto.getPhone() != null && !dto.getPhone().isEmpty())
                ? dto.getPhone()
                : dto.getEmail();

        // 3. 从 Redis 取验证码
        String key = "code:" + target;
        return key;
    }

    @Override
    public User login(UserLoginDTO dto) {
        String username = dto.getUsername();
        String email = dto.getEmail();
        String phone = dto.getPhone();

        User user = null;

        if (username != null && !username.trim().isEmpty()) {
            user = userMapper.selectByUsername(username);
        } else if (email != null && !email.trim().isEmpty()) {
            user = userMapper.selectByEmail(email);
        } else if (phone != null && !phone.trim().isEmpty()) {
            user = userMapper.selectByPhone(phone);
        } else {
            throw new BusinessException(ResultCode.PARAM_ERROR);
        }

        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }

        if (!PasswordUtil.matches(dto.getPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }
        return user;
    }

    @Override
    public void sendCode(String phone, String email, String ip) {
        // 1. 参数校验（必须有一个）
        if ((phone == null || phone.isEmpty()) && (email == null || email.isEmpty())) {
            throw new BusinessException(ResultCode.REGISTER_TYPE_NOT_SELECTED);
        }

        String target = phone != null && !phone.isEmpty() ? phone : email;

        // 2. 限流（防刷）——同一个目标60秒内只能发一次
        String limitKey = "code:limit:" + target;
        if (Boolean.TRUE.equals(redisTemplate.hasKey(limitKey))) {
            throw new BusinessException(ResultCode.SEND_CODE_TOO_FREQUENTLY);
        }

        // 3. 生成验证码
        String code = String.valueOf((int)((Math.random() * 9 + 1) * 100000));

        // 4. 存 Redis（5分钟有效）
        String codeKey = "code:" + target;
        redisTemplate.opsForValue().set(codeKey, code, 5, TimeUnit.MINUTES);

        // 5. 设置限流key（60秒）
        redisTemplate.opsForValue().set(limitKey, "1", 60, TimeUnit.SECONDS);

        // 6. 发送验证码（这里先打印，后面再接短信/邮件）
        if (phone != null && !phone.isEmpty()) {
            System.out.println("发送短信验证码到 " + phone + " ：" + code);
        } else {
            System.out.println("发送邮箱验证码到 " + email + " ：" + code);

            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom("3062835400@qq.com");
            message.setTo(email);
            message.setSubject("注册验证码");
            message.setText(
                    "您好，\n\n" +
                            "您正在注册秒杀系统账号。\n" +
                            "验证码为：" + code + "\n\n" +
                            "有效期：5分钟，请勿泄露给他人。\n\n" +
                            "如果不是您本人操作，请忽略本邮件。"
            );

            mailSender.send(message);
        }
    }
}

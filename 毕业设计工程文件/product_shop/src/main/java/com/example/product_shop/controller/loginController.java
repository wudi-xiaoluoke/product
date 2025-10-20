package com.example.product_shop.controller;

import com.example.product_shop.JWT.JwtClaimsConstant;
import com.example.product_shop.JWT.JwtProperties;
import com.example.product_shop.JWT.JwtUtil;
import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.UserloginVo;
import com.example.product_shop.service.UserServiceImp;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@Slf4j
public class loginController {
    @Autowired
    private UserServiceImp userServiceImp;
    @Autowired
    private JwtProperties jwtProperties;


        @PostMapping  ("/login")
        @ApiOperation("登录功能")
     public Result<UserloginVo> login(@RequestBody UserDTO userDTO){
            log.info("用户登录：{}",userDTO);
            
            // 添加参数验证
            if (userDTO == null || userDTO.getUsername() == null || userDTO.getPassword() == null) {
                return Result.error("用户名或密码不能为空");
            }
            
            try {
                User user = userServiceImp.login(userDTO);
                
                // 确保 JWT 配置正确
                if (jwtProperties.getAdminSecretKey() == null || jwtProperties.getAdminTtl() <= 0) {
                    log.error("JWT配置错误：secretKey={}, ttl={}", 
                        jwtProperties.getAdminSecretKey(), 
                        jwtProperties.getAdminTtl());
                    return Result.error("系统配置错误");
                }
                
                //登录成功后生成JWT令牌
                Map<String, Object> claims = new HashMap<>();
                claims.put(JwtClaimsConstant.EMP_ID, user.getId());
                String token = JwtUtil.createJWT(
                        jwtProperties.getAdminSecretKey(),
                        jwtProperties.getAdminTtl(),
                        claims);
                UserloginVo userloginVo = UserloginVo.builder()
                        .id(user.getId())
                        .userName(user.getUsername())
                        .token(token)
                        .build();

                return Result.success(userloginVo);
            } catch (Exception e) {
                log.error("登录失败：", e);
                return Result.error("登录失败：" + e.getMessage());
            }
        }

}

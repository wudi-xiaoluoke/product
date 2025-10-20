package com.example.product_shop.controller;

import cn.hutool.core.util.StrUtil;
import com.example.product_shop.Exception.MessageConstant;
import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.VO.UserVo;
import com.example.product_shop.service.UserService;
import com.example.product_shop.service.UserServiceImp;
import com.example.product_shop.utils.AliOssUtil;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Autowired
    private AliOssUtil aliOssUtil;
    @Autowired
    private UserServiceImp userServiceImp;

    @PostMapping
    @ApiOperation("注册用户")
    public Result save(@RequestBody UserDTO userDTO){
        log.info("注册用户:{}",userDTO);
//            if (StrUtil.isBlank(userDTO.getUsername()) || StrUtil.isBlank(userDTO.getPassword())) {
//                return Result.error("用户名或密码为空");
//            }

        return userServiceImp.save(userDTO);
    }
    @PostMapping("/changePassword")
    @ApiOperation("修改密码/忘记密码")
        public Result updatePassword(@RequestBody UserDTO userDTO){
        String password = userDTO.getNewPassword();
        Integer id = userDTO.getId();
        System.out.println("前端传递的密码："+password);
        System.out.println("前端传递的id："+id);
        userServiceImp.updatePassword(userDTO);
        return Result.success();
    }

    @PostMapping("/logout")
    @ApiOperation("用户退出")
    public Result<String> logout() {
        return Result.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询个人信息")
    public Result<UserVo> saveId(@PathVariable long id){
        UserVo userVo = userServiceImp.saveId(id);
        return Result.success(userVo);
    }

    //更新用户数据
    @PutMapping("/update")
    @ApiOperation(("更新用户数据"))
    public Result updateUser(@RequestBody UserDTO userDTO){
        userServiceImp.updateUser(userDTO);
        return Result.success();
    }

    @PostMapping("/updateBalance")
    @ApiOperation("更新用户金额")
    public  Result updateBalance(@RequestBody UserDTO userDTO){

        userServiceImp.updateBalance(userDTO);
        return Result.success();
    }
    @PostMapping("/upload")
    @ApiOperation("文件上传")
    public Result<String> upload(MultipartFile file ,@RequestParam Long userId){
        log.info("文件上传:{}",file);
        try {
            String originalFilename = file.getOriginalFilename();
            //截取原始文件名的后缀
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            //构造新文件名称
            String objectName = UUID.randomUUID().toString() + extension;

            String filePath = aliOssUtil.upload(file.getBytes(), objectName);

            // 将文件路径存储到数据库
            userServiceImp.updateUserAvatar(userId, filePath);
            return Result.success(filePath);
        } catch (IOException e) {
            log.error("文件上传失败：{}",e);

        }
        return Result.error(MessageConstant.UPLOAD_FAILED);
    }
    @PostMapping("/sendverificationcode")
    public Map<String, Object> sendVerificationCode(@RequestBody Map<String, String> request) {
        String account = request.get("account");
        String phone = request.get("phone");
        String errorMessage = userServiceImp.sendVerificationCode(phone);
        Map<String, Object> response = new HashMap<>();
        if (errorMessage != null) {
            response.put("success", false);
            response.put("message", errorMessage);
        } else {
            response.put("success", true);
            response.put("message", "验证码已发送");
        }
        return response;
    }
    @PostMapping("/resetpassword")
    public Map<String, Object> resetPassword(@RequestBody Map<String, String> request) {
        String phone = request.get("phone");
        String newPassword = request.get("newPassword");
        String verificationCode = request.get("verificationCode");
        String errorMessage = userServiceImp.resetPassword(phone, newPassword, verificationCode);
        Map<String, Object> response = new HashMap<>();
        if (errorMessage != null) {
            response.put("success", false);
            response.put("message", errorMessage);
        } else {
            response.put("success", true);
            response.put("message", "密码重置成功");
        }
        return response;
    }
}
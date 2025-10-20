package com.example.product_shop.controller;

import com.example.product_shop.Exception.MessageConstant;
import com.example.product_shop.JWT.JwtClaimsConstant;
import com.example.product_shop.JWT.JwtProperties;
import com.example.product_shop.JWT.JwtUtil;
import com.example.product_shop.Mapper.ProductMapper;
import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.BusinessDTO;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.BusinessLoginVO;
import com.example.product_shop.pojo.VO.UserloginVo;
import com.example.product_shop.service.BusinessServicImpl;
import com.example.product_shop.service.ProductServiceImpl;
import com.example.product_shop.utils.AliOssUtil;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/admin/business")
public class BusinessController {
    @Autowired
    private ProductServiceImpl productService;
    @Autowired
    private AliOssUtil aliOssUtil;
    @Autowired
    BusinessServicImpl businessServic;
    @Autowired
    private JwtProperties jwtProperties;
    @GetMapping
    @ApiOperation("查寻商家")
    public Result<List<Business>> selectall(){
        List<Business> selectall = businessServic.selectall();

        return Result.success(selectall);
    }
@PutMapping
@ApiOperation("更新商家数据")
public Result update(@RequestBody BusinessDTO businessDTO){
        businessServic.update(businessDTO);
        return Result.success();
}

    @ApiOperation("根据商家id查询商家信息")
    @GetMapping("/{id}")
    public Result<Business> getById(@PathVariable long id){
        Business business = businessServic.getById(id);
        return Result.success(business);
    }

    @PostMapping("/login")
    @ApiOperation("商家登录")
    public Result BusinessLogin(@RequestBody BusinessDTO businessDTO){
        log.info("用户登录：{}",businessDTO);

        // 添加参数验证
        if (businessDTO == null || businessDTO.getUsername() == null || businessDTO.getPassword() == null) {
            return Result.error("用户名或密码不能为空");
        }

        try {
            Business business = businessServic.login(businessDTO);

            // 确保 JWT 配置正确
            if (jwtProperties.getAdminSecretKey() == null || jwtProperties.getAdminTtl() <= 0) {
                log.error("JWT配置错误：secretKey={}, ttl={}",
                        jwtProperties.getAdminSecretKey(),
                        jwtProperties.getAdminTtl());
                return Result.error("系统配置错误");
            }

            //登录成功后生成JWT令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put(JwtClaimsConstant.EMP_ID, business.getId());
            String token = JwtUtil.createJWT(
                    jwtProperties.getAdminSecretKey(),
                    jwtProperties.getAdminTtl(),
                    claims);
            BusinessLoginVO businessLoginVO = BusinessLoginVO.builder()
                    .id(business.getId())
                    .userName(business.getUsername())
                    .token(token)
                    .build();

            return Result.success(businessLoginVO);
        } catch (Exception e) {
            log.error("登录失败：", e);
            return Result.error("登录失败：" + e.getMessage());
        }
    }
//    @PostMapping("/upload")
//    @ApiOperation("上传商品图片")
//    public Result<String> upload(MultipartFile file , @RequestParam Integer id){
//        log.info("文件上传:{}",file);
//        try {
//            String originalFilename = file.getOriginalFilename();
//            //截取原始文件名的后缀
//            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
//            //构造新文件名称
//            String objectName = UUID.randomUUID().toString() + extension;
//
//            String filePath = aliOssUtil.upload(file.getBytes(), objectName);
//
//            // 将文件路径存储到数据库
//            productService.updateproductAvatar(id, filePath);
//            return Result.success(filePath);
//        } catch (IOException e) {
//            log.error("文件上传失败：{}",e);
//
//        }
//        return Result.error(MessageConstant.UPLOAD_FAILED);
//    }

        @GetMapping("/authentication/{adminId}")
        @ApiOperation("根据管理员id查询商家数据")
        public Result<List<Business>> selectByAdminId(@PathVariable Integer adminId){
            List<Business> selectByAdminId = businessServic.selectByAdminId(adminId);

            return Result.success(selectByAdminId);
    }
    @PostMapping("/cancelAuthorize")
    @ApiOperation("书记取消对商家的认证")
    public Result cancelAuthorize(@RequestBody BusinessDTO businessDTO){
        businessServic.cancelAuthorize(businessDTO);
        return Result.success();
    }
    @PostMapping()
    @ApiOperation("商家注册")
    public Result businessRegister(@RequestBody BusinessDTO businessDTO){
        businessServic.register(businessDTO);
        return Result.success();
    }
}

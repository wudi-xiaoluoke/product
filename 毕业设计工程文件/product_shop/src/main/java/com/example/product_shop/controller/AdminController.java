package com.example.product_shop.controller;

import com.example.product_shop.JWT.JwtClaimsConstant;
import com.example.product_shop.JWT.JwtProperties;
import com.example.product_shop.JWT.JwtUtil;
import com.example.product_shop.pojo.Admin;
import com.example.product_shop.pojo.Category;
import com.example.product_shop.pojo.DTO.AdminDTO;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.DTO.authorizeDTO;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.AdminVO;
import com.example.product_shop.pojo.VO.ProductVO;
import com.example.product_shop.pojo.VO.UserloginVo;
import com.example.product_shop.service.*;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@Slf4j
public class AdminController {
    @Autowired
    private UserServiceImp userServiceImp;
    @Autowired
    private BusinessServicImpl businessServic;
    @Autowired
    private ProductServiceImpl productService;
    @Autowired
    private AdminServiceImpl adminService;
    @Autowired
    JwtProperties jwtProperties;
    @Autowired
    CategoryService categoryService;
    @PostMapping("/admin/login")
    @ApiOperation("登录功能")
    public Result<AdminVO> login(@RequestBody AdminDTO adminDTO){
        log.info("管理员登录：{}",adminDTO);

        // 添加参数验证
        if (adminDTO == null || adminDTO.getUsername() == null || adminDTO.getPassword() == null) {
            return Result.error("用户名或密码不能为空");
        }

        try {
            AdminVO admin = adminService.login(adminDTO);

            // 确保 JWT 配置正确
            if (jwtProperties.getAdminSecretKey() == null || jwtProperties.getAdminTtl() <= 0) {
                log.error("JWT配置错误：secretKey={}, ttl={}",
                        jwtProperties.getAdminSecretKey(),
                        jwtProperties.getAdminTtl());
                return Result.error("系统配置错误");
            }

            //登录成功后生成JWT令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put(JwtClaimsConstant.EMP_ID, admin.getId());
            String token = JwtUtil.createJWT(
                    jwtProperties.getAdminSecretKey(),
                    jwtProperties.getAdminTtl(),
                    claims);
            AdminVO adminVO = AdminVO.builder()
                    .id(admin.getId())
                    .role(admin.getRole())
                    .username(admin.getUsername())
                    .token(token)
                    .build();

            return Result.success(adminVO);
        } catch (Exception e) {
            log.error("登录失败：", e);
            return Result.error("登录失败：" + e.getMessage());
        }
    }
    @GetMapping("/admin/shuji")
    @ApiOperation("书记列表")
    public Result<List<Admin>> getShuji(){
        List<Admin> shuji = adminService.getShuji();

        return  Result.success(shuji);
    }
    @GetMapping("/admin/user")
    @ApiOperation("用户管理")
    public Result<List<User>> getUser(){
        List<User> user =  adminService.getUser();
        return  Result.success(user);
    }
    @DeleteMapping("/admin/{id}")
    @ApiOperation("删除商家")
    public Result deleteBusiness(@PathVariable long id){
        adminService.deleteBusiness(id);
        return Result.success();
    }
    @GetMapping("/admin/categories")
    @ApiOperation("查询商品分类")
    public Result<List<Category>> selectCategories(){
        List<Category> categories = categoryService.selectCategories();
        return Result.success(categories);
    }
    @PutMapping("/admin/createshuji")
    @ApiOperation("新增书记")
    public Result CreateShuji(@RequestBody AdminDTO adminDTO){
        adminService.CreateShuji(adminDTO);
        return Result.success();
    }

    @GetMapping("/admin/shuji/{id}")
    @ApiOperation("根据id查询书记信息")
    public Result getByIdshuji(@PathVariable long id){
        AdminVO byIdshuji = adminService.getByIdshuji(id);
        return  Result.success(byIdshuji);
    }

    @PutMapping("/admin/updateshuji")
    @ApiOperation("更新书记信息")
    public Result updateShuji(@RequestBody AdminDTO adminDTO){
        adminService.updateShuji(adminDTO);
        return Result.success();
    }

    @DeleteMapping("/admin/deleteshuji/{id}")
    @ApiOperation("根据id删除书记")
    public Result deleteShuji(@PathVariable long id){
        adminService.deleteByIdShuji(id);
        return  Result.success();
    }
    @PutMapping("/admin/updateproduct")
    @ApiOperation("更新商品信息")
    public Result updateProduct(@RequestBody ProductDTO productDTO){
        adminService.updateProduct(productDTO);
        return Result.success();
    }
    @PostMapping("/admin/authorize")
    @ApiOperation("书记对商家进行认证")
    public Result updateAuthorize(@RequestBody authorizeDTO authorizeDTO){
        businessServic.updateAuthorize(authorizeDTO);
        return Result.success();
    }

    @GetMapping("/admin/{id}")
    @ApiOperation("根据管理员id查询管理员信息")
    public Result<AdminVO> getByIdAdmin(@PathVariable Integer id){
        AdminVO byIdAdmin = adminService.getByIdAdmin(id);
        return Result.success(byIdAdmin);
    }
    @PostMapping("/admin/update")
    @ApiOperation("修改管理员的个人信息")
    public Result updateAdmin(@RequestBody AdminDTO adminDTO){
        adminService.updateAdmin(adminDTO);
        return Result.success();
    }
    @DeleteMapping("/admin/user/{id}")
    @ApiOperation("根据用户id删除用户数据")
    public Result deleteByIdUser(@PathVariable Integer id){
        userServiceImp.deleteByIdUser(id);
        return Result.success();
    }

}

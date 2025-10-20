package com.example.product_shop.service;

import com.example.product_shop.Exception.MessageConstant;
import com.example.product_shop.Exception.PasswordErrorException;
import com.example.product_shop.Mapper.AdminMapper;
import com.example.product_shop.Mapper.ProductMapper;
import com.example.product_shop.pojo.Admin;
import com.example.product_shop.pojo.DTO.AdminDTO;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.Product;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.AdminVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import javax.security.auth.login.AccountNotFoundException;
import java.util.List;

@Service
public class AdminServiceImpl  implements  AdminService{

    @Autowired
    private AdminMapper adminMapper;
    @Autowired
    private ProductMapper productMapper;
    @Override
    public AdminVO login(AdminDTO adminDTO) {
        //登录功能

        String username = adminDTO.getUsername();
        String password = adminDTO.getPassword();

        //根据用户名查询数据库数据
        AdminVO admin = adminMapper.getByUsername(username);

        //处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (admin == null){
            //账号不存在
            try {
                throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
            } catch (AccountNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        //密码比对
        //前端传过来的密文进行加密处理
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(admin.getPassword())){
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        return admin;
    }


    //书记查询
    @Override
    public List<Admin> getShuji() {
       return adminMapper.getShuji();
    }
//用户查询
    @Override
    public List<User> getUser() {

        return  adminMapper.getUser();
    }

    //删除商家
    @Override
    public void deleteBusiness(long id) {
        adminMapper.deletBusiness(id);
    }


    //新建书记
    @Override
    public void CreateShuji(AdminDTO adminDTO) {
        Admin admin =new Admin();
        BeanUtils.copyProperties(adminDTO,admin);
        //向表中插入数据
        adminMapper.CreateShuji(admin);
    }

    @Override
    public AdminVO getByIdshuji(long id) {

        return  adminMapper.getByIdshuji(id);
    }


    //修改书记信息
    @Override
    public void updateShuji(AdminDTO adminDTO) {
        adminMapper.updateShuji(adminDTO);
    }


    //根据id删除书记
    @Override
    public void deleteByIdShuji(long id) {
        adminMapper.deleteByIdShuji(id);
    }

    @Override
    public void updateProduct(ProductDTO productDTO) {
        adminMapper.updateProduct(productDTO);
    }

    //根据id查询管理员数据
    @Override
    public AdminVO getByIdAdmin(Integer id) {

        return adminMapper.getByIdAdmin(id);
    }

    @Override
    public void updateAdmin(AdminDTO adminDTO) {
        adminMapper.updateAdmin(adminDTO);
    }


}

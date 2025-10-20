package com.example.product_shop.service;

import com.example.product_shop.Exception.MessageConstant;
import com.example.product_shop.Exception.PasswordErrorException;
import com.example.product_shop.Mapper.BusinessMapper;
import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.BusinessDTO;
import com.example.product_shop.pojo.DTO.authorizeDTO;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.User;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import javax.security.auth.login.AccountNotFoundException;
import java.util.List;

@Service
public class BusinessServicImpl implements BusinessService{
    @Autowired
    BusinessMapper businessMapper;
    @Override
    public List<Business> selectall() {

        return businessMapper.selectall();
    }


    //根据用户id查询数据
    public Business getById(long id) {

        return  businessMapper.getBYId(id);
    }


    //更新商家数据
    @Override
    public void update(BusinessDTO businessDTO) {
        Business business = new Business();
        BeanUtils.copyProperties(businessDTO,business);
        businessMapper.update(business);
    }

    @Override
    public Business login(BusinessDTO businessDTO) {
        String username = businessDTO.getUsername();
        String password = businessDTO.getPassword();

        //根据用户名查询数据库数据
        Business business = businessMapper.getByUsername(businessDTO);

        //处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (business == null){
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
        if (!password.equals(business.getPassword())){
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        return business;
    }

    //书记对商家进行认证
    public void updateAuthorize(authorizeDTO authorizeDTO) {
        Integer id = authorizeDTO.getId();
        Integer authentication = authorizeDTO.getAdminId();
        businessMapper.updateAuthorize(id,authentication);
    }

    @Override
    public List<Business> selectByAdminId(Integer adminId) {
        Integer authentication = new Business().getAuthentication();
        authentication =adminId;
        return businessMapper.selectByAdminId(authentication);
    }


    //书记取消对商家的认证
    @Override
    public void cancelAuthorize(BusinessDTO businessDTO) {
        Integer id = businessDTO.getId();
        Integer authentication = businessDTO.getAuthentication();
        businessMapper.cancelAuthorize(id,authentication);
    }

    @Override
    public void register(BusinessDTO businessDTO) {
        // 对密码进行 MD5 加密
        String password = businessDTO.getPassword();
        if (password != null) {
            password = DigestUtils.md5DigestAsHex(password.getBytes());
            businessDTO.setPassword(password);
        }
        businessMapper.businessRegister(businessDTO);
    }
}

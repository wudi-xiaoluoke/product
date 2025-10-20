package com.example.product_shop.service;

import com.example.product_shop.Exception.MessageConstant;
import com.example.product_shop.Exception.PasswordErrorException;
import com.example.product_shop.Mapper.OrderMapper;
import com.example.product_shop.Mapper.UserMapper;
import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.logging.Logger;
import org.mybatis.logging.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;

import javax.security.auth.login.AccountNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Slf4j
@Service
public class UserServiceImp extends MessageConstant implements UserService {
    private Map<String, String> verificationCodes = new HashMap<>();//储存手机号和验证码
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImp.class);
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private OrderMapper orderMapper;

    @Override
    public User login(UserDTO userDTO) {

        //登录功能

        String username = userDTO.getUsername();
        String password = userDTO.getPassword();

        //根据用户名查询数据库数据
        User user = userMapper.getByUsername(username);

        //处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (user == null) {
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
        if (!password.equals(user.getPassword())) {
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        return user;
    }


    //用户注册
    public Result save(UserDTO userDTO) {
        User byUsername = userMapper.getByUsername(userDTO.getUsername());
        //判断用户是否存在
        if (byUsername != null) {
            return Result.error("用户已存在");
        }
        User user = new User();

        //将注册密码进行MD5加密
        String password = userDTO.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        //将原密码修改为加密后的密码
        userDTO.setPassword(password);

        //对象属性拷贝
        BeanUtils.copyProperties(userDTO, user);
//        //设置密码
//        user.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
        //设置当前记录的创建时间和修改时间
//        user.setCreateTime(LocalDateTime.now());
//        user.setUpdateTime(LocalDateTime.now());
        //设置当前记录的创建人和修改人id
        //当前登录用户的id
//        user.setCreateUser(BaseContext.getCurrentId());
//        user.setUpdateUser(BaseContext.getCurrentId());
        userMapper.insert(user);
        return Result.success();
    }


    //根据id查询用户信息
    @Override
    public UserVo saveId(long id) {
        UserVo userVo = userMapper.getId(id);
        return userVo;
    }


    //更新用户数据
    @Override
    public void updateUser(UserDTO userDTO) {
        userMapper.updateUser(userDTO);
    }


    //更新用户金额
    @Override
    public void updateBalance(UserDTO userDTO) {
        Integer newBalance = userDTO.getNewBalance();
        if (newBalance == null) {
            log.info("新余额为空");
        }
        Integer id = userDTO.getId();
        Integer balance;
        balance = newBalance;
        if (balance == null) {
            log.info("更新后余额为空");
        }
        log.info("更新的余额：", balance);
        userMapper.updateBalance(id, balance);
    }

    @Override
    public void updateUserAvatar(Long userId, String filePath) {
        UserVo user = userMapper.getId(userId);
        if (user != null) {
            user.setImage(filePath); // 更新头像 URL
            userMapper.updateByIdUser(user); // 更新数据库
        } else {
            throw new RuntimeException("用户不存在");
        }
    }

    //修改密码
    @Override
    public void updatePassword(UserDTO userDTO) {
        //将注册密码进行MD5加密
        String password = userDTO.getNewPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        //将原密码修改为加密后的密码
        userDTO.setPassword(password);
        String password1 = userDTO.getPassword();
        System.out.println(password1);
        Integer id = userDTO.getId();
        System.out.println(id);
        int i = userMapper.updatePassword(userDTO);
        if (i == 0) {
            throw new RuntimeException("密码更新失败，可能用户 ID 不存在");
        }
    }

    @Override
    public void payUpdateBalance(Integer id, float v) {
        try {
            UserVo userVo = userMapper.getId(id);
            if (userVo != null) {
                Integer balance = userVo.getBalance();
                log.info("用户当前余额：{}，充值金额：{}", balance, v);
                if (balance != null) {
                    // 计算新的余额
                    int newBalance = balance + (int) (v * 100);
                    log.info("用户新余额：{}", newBalance);
                    // 更新数据库中的余额
                    userMapper.payUpdateBalance(id, newBalance);
                    log.info("用户余额更新成功，用户 ID：{}，新余额：{}", id, newBalance);
                } else {
                    log.error("用户当前余额为空，用户 ID：{}", id);
                }
            } else {
                log.error("未找到用户信息，用户 ID：{}", id);
            }
        } catch (Exception e) {
            log.error("用户余额更新失败，用户 ID：{}，金额：{}", id, v, e);
        }
    }

    @Override
    @Transactional
    public void deleteByIdUser(Integer id) {
        try {
            int userid = id;
            orderMapper.deleteByIdUser(userid);
            userMapper.deleteByIdUser(id);
        } catch (Exception e) {
            log.error("删除用户及其相关订单数据失败，用户ID：{}", id, e);
            throw new RuntimeException("删除用户及其相关订单数据失败", e);
        }

    }

    public String sendVerificationCode(String phone) {
        User user = userMapper.findByAccountAndPhone(phone);
        if (user == null) {
            return "账号或手机号不正确";
        }
        String code = generateVerificationCode();
        verificationCodes.put(phone, code);
        // 这里可以添加发送验证码的逻辑，如短信、邮件等
        System.out.println("验证码: " + code + " 已发送至 " + phone);
        return null;
    }

    public String resetPassword(String phone, String newPassword, String verificationCode) {
        User user = userMapper.findByAccountAndPhone(phone);
        if (user == null) {
            return "账号或手机号不正确";
        }
        if (!verificationCodes.containsKey(phone) ||!verificationCodes.get(phone).equals(verificationCode)) {
            return "验证码不正确";
        }
        // 对新密码进行 MD5 加密
        newPassword = DigestUtils.md5DigestAsHex(newPassword.getBytes());
        userMapper.updatePasswordByPhone(phone, newPassword);
        verificationCodes.remove(phone);
        return null;
    }

    private String generateVerificationCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
}
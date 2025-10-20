package com.example.product_shop.Mapper;

import com.example.product_shop.annotation.AutoFill;
import com.example.product_shop.enumeration.OperationType;
import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.UserVo;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {

    //根据用户名查询员工
    @Select("select * from product_db.users where username= #{username}")
    User getByUsername(String username);

    //插入用户数据
    @Insert("insert into product_db.users (username, password, phone, gender, id_number, image, create_time, update_time)"
            +"values "+
            "(#{username},#{password},#{phone},#{gender},#{idNumber},#{image},#{createTime},#{updateTime})")
    @AutoFill(value = OperationType.INSERT)
    void insert(User user);

    //根据id查询用户
    @Select("select * from product_db.users where id=#{id}")
    UserVo getId(long id);

    //更新用户数据
    void updateUser(UserDTO userDTO);

    //更新用户金额
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.users set balance=#{balance} where id = #{id}")
    void updateBalance(@Param("id") Integer id ,@Param("balance") Integer balance);

    //根据id更新用户数据
    @AutoFill(value = OperationType.UPDATE)
    void updateByIdUser(UserVo user);

    //修改密码
    @AutoFill(value = OperationType.UPDATE)
    int updatePassword(UserDTO userDTO);
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.users set balance =#{balance} where id =#{id}")
    void payUpdateBalance(@Param("id") Integer id,@Param("balance") Integer balance);

    //根据用户id删除用户数据
    @Delete("delete  from product_db.users where  id =#{id}")
    void deleteByIdUser(Integer id);
//生成验证码
    User findByAccountAndPhone(String phone);
    @AutoFill(value = OperationType.UPDATE)
    void updatePasswordByPhone(@Param("phone") String phone, @Param("newpassword") String newPassword);
}
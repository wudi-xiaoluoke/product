package com.example.product_shop.Mapper;

import com.example.product_shop.annotation.AutoFill;
import com.example.product_shop.enumeration.OperationType;
import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.BusinessDTO;
import com.example.product_shop.pojo.DTO.authorizeDTO;
import com.example.product_shop.pojo.Result;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BusinessMapper {
    @Select("select * from product_db.business ")
    List<Business> selectall();


//根据id查询用户信息
@Select("select * from product_db.business where id = #{id}")
    Business getBYId(long id);


//更新商家数据
@AutoFill(value = OperationType.UPDATE)
    void update(Business business);

    //查询商家账户是否存在
@Select("select * from product_db.business where username = #{username}")
    Business getByUsername(BusinessDTO businessDTO);

    //书记根据商家id进行认证
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.business set authentication=#{authentication} where id =#{id}")
    void updateAuthorize(@Param("id") int id, @Param("authentication") int authentication);

    //根据管理员id查询商家
    @Select("select * from product_db.business where authentication=#{authentication}")
    List<Business> selectByAdminId(Integer authentication);


    //书记取消商家的认证
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.business set authentication=#{authentication} where id=#{id}")
    void cancelAuthorize(@Param("id")int id,@Param("authentication") int authentication);

    @Insert("insert into product_db.business (username, password, phone,create_time, update_time)"
            +"values "+
            "(#{username},#{password},#{phone},#{createTime},#{updateTime})")
    @AutoFill(value = OperationType.INSERT)
    void businessRegister(BusinessDTO businessDTO);
}

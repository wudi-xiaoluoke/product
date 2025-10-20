package com.example.product_shop.Mapper;

import com.example.product_shop.annotation.AutoFill;
import com.example.product_shop.enumeration.OperationType;
import com.example.product_shop.pojo.Admin;
import com.example.product_shop.pojo.DTO.AdminDTO;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.AdminVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.yaml.snakeyaml.events.Event;

import java.util.List;

@Mapper
public interface AdminMapper {

    //根据用户名查询管理员

    @Select("select * from product_db.admin where username= #{username}")
    AdminVO getByUsername(String username);


    @Select("select  * from  product_db.admin where  role = '书记'")
    List<Admin> getShuji();

    @Select("select * from product_db.users;")
    List<User> getUser();

    //删除商家
    @Delete("delete from product_db.business where id =#{id}")
    void deletBusiness(long id);

    //新增书记
    void CreateShuji(Admin admin);


    //根据id查询书记
    @Select("select * from product_db.admin where id=#{id}")
    AdminVO getByIdshuji(long id);


    //修改书记信息
    @AutoFill(value = OperationType.UPDATE)
    void updateShuji(AdminDTO adminDTO);

    //根据id删除书记
    @Delete("delete from product_db.admin where id =#{id}")
    void deleteByIdShuji(long id);

    //根据商品id 更新商品数据
    @AutoFill(value = OperationType.UPDATE)
    void updateProduct(ProductDTO productDTO);

    @Select("select * from product_db.admin where id=#{id}")
    AdminVO getByIdAdmin(Integer id);

    @AutoFill(value = OperationType.UPDATE)
    void updateAdmin(AdminDTO adminDTO);
}

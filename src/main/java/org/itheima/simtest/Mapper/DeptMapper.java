package org.itheima.simtest.Mapper;

import org.apache.ibatis.annotations.*;
import org.itheima.simtest.Pojo.Dept;

import java.util.List;

@Mapper
public interface DeptMapper {
    // 查询所有部门
    @Select("select * from dept")
       List<Dept> list();
    // 删除部门
    @Delete("delete from dept where id=#{id}")
    void delete(Integer id);

    // 新增部门

 //@Insert("insert into dept(id, name, create_time, update_time) VALUES (#{id}, #{name}, now(),now())")
   @Insert("insert into dept(name, create_time, update_time) VALUES (#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

   // 1.设置回显
   @Select("select * from dept where id=#{id}")
    Dept getInfo(Integer id);

    //2.修改数据
  //  @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id} ")
    void update(Dept dept);
}

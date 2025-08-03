package org.itheima.simtest.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.itheima.simtest.Pojo.Emp;
import org.itheima.simtest.Pojo.EmpQueryParam;

import java.util.List;

@Mapper
public interface EmpMapper {
    /* // 查询总记录数
     @Select("select count(*) from emp")
     Long count();
     // 分页查询
     @Select("select e. *, d.name deptName from emp e left join dept d on e.dept_id = d.id limit #{start},#{pageSize}")
     List<Emp> page(Integer start, Integer pageSize);*/
    // 分页插件
    //  @Select("select e. *, d.name deptName from emp e left join dept d on e.dept_id = d.id ")
    List<Emp> list(EmpQueryParam param);
  //新增员工
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp values (null,#{username},#{password},#{name},#{gender},#{phone},#{job}," +
            " #{salary},#{image},#{entryDate}, #{deptId},#{createTime},#{updateTime})")
    void add(Emp emp);


}

package org.itheima.simtest.Service;

import org.itheima.simtest.Mapper.DeptMapper;
import org.itheima.simtest.Pojo.Dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public  class DeptServicelmpl  implements DeptService{
    @Autowired
    private DeptMapper deptMapper;
    // 查询所有部门
    public List<Dept> list(){
        return deptMapper.list();
    }
    // 删除部门
    @Override
    public void delete(Integer id) {
        deptMapper.delete(id);

    }

     // 添加部门
    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.add(dept);
    }

      //设置回显
    @Override
    public Dept getInfo(Integer id) {

        return deptMapper.getInfo(id);
    }

    // 修改数据
    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }


}



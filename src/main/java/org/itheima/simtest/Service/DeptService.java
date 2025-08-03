package org.itheima.simtest.Service;

import org.itheima.simtest.Pojo.Dept;

import java.util.List;

public interface DeptService {

    // 查询所有部门
    List<Dept> list();

 // 删除部门
    void delete(Integer id);
//添加
    void add(Dept dept);
/*
* 修改
* 1.设置回显*/

    Dept getInfo(Integer id);
//2.修改数据
    void update(Dept dept);
}

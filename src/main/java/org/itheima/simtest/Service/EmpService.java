package org.itheima.simtest.Service;

import org.itheima.simtest.Pojo.Emp;
import org.itheima.simtest.Pojo.EmpQueryParam;
import org.itheima.simtest.Pojo.PageBean;

public interface EmpService {
    // 分页查询
   // PageBean page(Integer page, Integer pageSize);

    PageBean page(EmpQueryParam param);

    void add(Emp emp);
}

package org.itheima.simtest.Service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.itheima.simtest.Mapper.EmpExprMapper;
import org.itheima.simtest.Mapper.EmpMapper;
import org.itheima.simtest.Pojo.Emp;
import org.itheima.simtest.Pojo.EmpExpr;
import org.itheima.simtest.Pojo.EmpQueryParam;
import org.itheima.simtest.Pojo.PageBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@Transactional // 开启事务管理
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    /*  // 分页查询
      @Override
      public PageBean page(Integer page, Integer pageSize) {
      //1. 调用mapper查询总记录数
         Long  total=  empMapper.count();
      //2 . 调用mapper查询分页数据
          Integer start=(page-1)*pageSize;
          List<Emp> rows= empMapper.page(start,pageSize);
      // 3. 封装PageBean对象
          return new PageBean(total,rows);
      }*/
    // 分页查询
    @Override
    public PageBean page(EmpQueryParam  param) {
        // 1. 开启分页
        PageHelper.startPage(param.getPage(),param.getPageSize());
        // 调用mapper查询
        List<Emp> empList= empMapper.list(param);
        // 封装PageBean对象
        Page p= (Page) empList;
      //  return new PageBean(p.getTotal(), empList);
        // 获取分页结果
        return new PageBean(p.getTotal(), p.getResult());
    }
    // 添加员工

    @Override
    public void add(Emp emp) {
       emp.setPassword("123456");
       emp.setCreateTime(LocalDateTime.now());
       emp.setUpdateTime(LocalDateTime.now());
       empMapper.add(emp);
        Integer id = emp.getId();
        log.info("添加员工成功，员工id：{}",id);
        // 调用mapper方法，保存员工的工作经历信息
        List<EmpExpr> exprList = emp.getExprList();
        //1.关联员工id
        if (!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(empr ->
                    empr.setEmpId(id));
            empExprMapper.insertBatch(exprList);


        }

    }
}

package org.itheima.simtest.Controller;

import lombok.extern.slf4j.Slf4j;
import org.itheima.simtest.Pojo.Emp;
import org.itheima.simtest.Pojo.EmpQueryParam;
import org.itheima.simtest.Pojo.PageBean;
import org.itheima.simtest.Pojo.Result;
import org.itheima.simtest.Service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
public class EmpController {
    @Autowired
    private EmpService empService;

    // 分页查询
//    @GetMapping("/emps")
//    public Result page(@RequestParam(defaultValue = "1")  Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize){
//        log.info("分页查询，参数：pageNum={},pageSize={}",page,pageSize);
//        PageBean pageBean = empService.page(page,pageSize);
//        return Result.success(pageBean);
//    }
    @GetMapping("/emps")
    public Result page(EmpQueryParam  param){
        log.info("分页查询，参数：{},{},{},{},{},{}",param.getName(),param.getGender(),param.getBegin(),param.getEnd(),param.getPage(),param.getPageSize());
        PageBean pageBean = empService.page(param);
        return Result.success(pageBean);
    }
    // 新增员工
    @PostMapping("/emps")
    public Result add(@RequestBody Emp emp){
        log.info("新增员工，数据：{}",emp);
        empService.add(emp);
        return Result.success();
    }
  }

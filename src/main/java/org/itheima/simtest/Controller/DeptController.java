package org.itheima.simtest.Controller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.itheima.simtest.Pojo.Dept;
import org.itheima.simtest.Pojo.Result;
import org.itheima.simtest.Service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {

  @Autowired
    private DeptService deptService;

  /*
  *  查询所有部门
  * */
    @GetMapping
    public Result list()
    {
        List<Dept> list = deptService.list();
        return Result.success( list);
    }
   //删除部门信息
    @DeleteMapping
    public Result delete(Integer id)//PathVariable的作用为获取路径中的参数
    {
         deptService.delete(id);
        log.info("删除部门，部门id：{}",id);
        return Result.success( );
    }
    // 添加部门信息
    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加部门，数据：{}",dept);
        deptService.add(dept);
        return Result.success( );
    }
    // 修改部门信息
    //1.设置回显
@GetMapping("{id}")
    public Result getInfo(@PathVariable Integer id ){
        Dept dept= deptService.getInfo(id);
        return Result.success(dept);
}
     //2修改数据
@PutMapping
  public  Result update(@RequestBody Dept dept){
    log.info("修改部门数据：{}",dept);
    deptService.update(dept);
    return Result.success( );
}
}

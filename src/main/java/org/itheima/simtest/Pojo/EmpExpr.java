package org.itheima.simtest.Pojo;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmpExpr {
     private Integer id; //ID
     private String company; //公司名称
     private String job; //职位
     private LocalDate begin; //开始时间
     private LocalDate end; //结束时间
     private Integer empId; //员工ID

}

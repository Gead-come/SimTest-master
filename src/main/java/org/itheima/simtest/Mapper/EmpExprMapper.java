package org.itheima.simtest.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.itheima.simtest.Pojo.EmpExpr;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    // 批量添加员工

    void insertBatch(List<EmpExpr> exprList);
}

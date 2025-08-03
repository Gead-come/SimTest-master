package org.itheima.simtest.Pojo;

import lombok.Data;

@Data
public class Result {
    private String code;
    private String message;
    private Object data;

    public static Result  success(){
        Result result = new Result();
        result.code = "200";
        result.message = "操作成功";
        return  result;
    }
    public static Result success(Object object ){
        Result result = new Result();
        result.code = "200";
        result.message = "操作成功";
        result.data = object;
        return  result;
    }
    public static Result error(String code,String message){
        Result result = new Result();
        result.code = code;
        result.message = message;
        return  result;
    }
}

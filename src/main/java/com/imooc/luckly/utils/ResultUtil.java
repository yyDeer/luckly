package com.imooc.luckly.utils;

import com.imooc.luckly.entity.Result;

/**
 * @Description
 * @Author sunqiyue
 * @Date 2021/6/18
 */
public class ResultUtil {

    public static Result success(Object object){
        Result result = new Result();
        result.setCode(200);
        result.setMsg("成功");
        result.setData(object);
        return result;
    }
    public static Result success(){
        return success(null);
    }


    public static Result error(Integer code  , String msg){
        Result result = new Result();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    public static Result error(String msg){
        return error(400,msg);
    }
}

package com.imooc.luckly.Handle;

import com.imooc.luckly.entity.Result;
import com.imooc.luckly.utils.ResultUtil;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @Description
 * @Author sunqiyue
 */
@ControllerAdvice
public class ExceptionHandle {

    @ExceptionHandler
    @ResponseBody
    public Result exceptionHandle(Exception e){
        return ResultUtil.error(401,e.getMessage());
    }
}
